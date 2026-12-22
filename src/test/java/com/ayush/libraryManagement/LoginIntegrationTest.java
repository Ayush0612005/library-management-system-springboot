package com.ayush.libraryManagement;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Needs MySQL
@SpringBootTest(properties = {
        "library.admin.username=librarian",
        "library.admin.password=test-only"
})
@AutoConfigureMockMvc
class LoginIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void configuredLoginGivesATokenThatOpensTheApi() throws Exception {
        String body = login("librarian", "test-only")
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        String token = JsonPath.read(body, "$.token");

        mvc.perform(get("/books").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void wrongPasswordIsUnauthorized() throws Exception {
        login("librarian", "wrong").andExpect(status().isUnauthorized());
    }

    @Test
    void oldHardCodedLoginNoLongerWorks() throws Exception {
        login("admin", "admin123").andExpect(status().isUnauthorized());
    }

    @Test
    void apiNeedsAToken() throws Exception {
        mvc.perform(get("/books")).andExpect(status().isUnauthorized());
    }

    private ResultActions login(String username, String password) throws Exception {
        return mvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\": \"" + username + "\", \"password\": \"" + password + "\"}"));
    }
}
