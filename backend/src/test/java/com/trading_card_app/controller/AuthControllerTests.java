package com.trading_card_app.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.trading_card_app.model.User;
import com.trading_card_app.repository.UserRepository;

// Uses an in-memory H2 database, so these tests run without PostgreSQL or Docker
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:auth-tests;MODE=PostgreSQL",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class AuthControllerTests {

    private static final String ASH = """
            {"username":"ash","password":"pikachu123","firstName":"Ash","role":"REGULAR"}""";

    @Autowired
    private WebApplicationContext context;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).apply(springSecurity()).build();
        userRepository.deleteAll();
    }

    @Test
    void registerCreatesUserWithoutReturningThePassword() throws Exception {
        register(ASH)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("ash"))
                .andExpect(jsonPath("$.role").value("REGULAR"))
                .andExpect(jsonPath("$.password").doesNotExist());
    }

    @Test
    void passwordIsStoredAsAHash() throws Exception {
        register(ASH);

        User saved = userRepository.findByUsername("ash").orElseThrow();

        assertThat(saved.getPassword()).isNotEqualTo("pikachu123");
        assertThat(passwordEncoder.matches("pikachu123", saved.getPassword())).isTrue();
    }

    @Test
    void registerRejectsAUsernameThatIsTaken() throws Exception {
        register(ASH);

        register(ASH).andExpect(status().isConflict());
    }

    @Test
    void registerRejectsAShortPassword() throws Exception {
        register("""
                {"username":"misty","password":"short","firstName":"Misty","role":"REGULAR"}""")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.password").exists());
    }

    @Test
    void nobodyCanRegisterAsAdmin() throws Exception {
        register("""
                {"username":"rocket","password":"password123","firstName":"Jessie","role":"ADMIN"}""")
                .andExpect(status().isBadRequest());

        assertThat(userRepository.existsByUsername("rocket")).isFalse();
    }

    @Test
    void businessAccountNeedsABusinessName() throws Exception {
        register("""
                {"username":"shop","password":"password123","firstName":"Brock","role":"BUSINESS"}""")
                .andExpect(status().isBadRequest());

        register("""
                {"username":"shop","password":"password123","firstName":"Brock","role":"BUSINESS",
                "businessName":"Pewter Cards"}""")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.businessName").value("Pewter Cards"));
    }

    @Test
    void loginKeepsTheUserLoggedInUntilLogout() throws Exception {
        register(ASH);
        MockHttpSession session = new MockHttpSession();

        login("ash", "pikachu123", session).andExpect(status().isOk());
        mockMvc.perform(get("/api/auth/me").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("ash"));

        mockMvc.perform(post("/api/auth/logout").session(session)).andExpect(status().isNoContent());
        assertThat(session.isInvalid()).isTrue();
    }

    @Test
    void loginRejectsAWrongPasswordAndAnUnknownUserTheSameWay() throws Exception {
        register(ASH);

        login("ash", "wrong-password", new MockHttpSession())
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Wrong username or password"));
        login("nobody", "pikachu123", new MockHttpSession())
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Wrong username or password"));
    }

    @Test
    void protectedEndpointNeedsLogin() throws Exception {
        mockMvc.perform(get("/api/auth/me")).andExpect(status().isUnauthorized());
    }

    @Test
    void regularUserCannotOpenAdminEndpoints() throws Exception {
        register(ASH);
        MockHttpSession session = new MockHttpSession();
        login("ash", "pikachu123", session);

        mockMvc.perform(get("/api/admin/users").session(session)).andExpect(status().isForbidden());
    }

    @Test
    void onlyTheAngularAppIsAllowedByCors() throws Exception {
        mockMvc.perform(options("/api/auth/login")
                        .header("Origin", "http://localhost:4200")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:4200"));
        mockMvc.perform(options("/api/auth/login")
                        .header("Origin", "http://evil.example")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isForbidden());
    }

    private ResultActions register(String json) throws Exception {
        return mockMvc.perform(post("/api/auth/register").contentType(MediaType.APPLICATION_JSON).content(json));
    }

    private ResultActions login(String username, String password, MockHttpSession session) throws Exception {
        String json = "{\"username\":\"%s\",\"password\":\"%s\"}".formatted(username, password);
        return mockMvc.perform(post("/api/auth/login").session(session)
                .contentType(MediaType.APPLICATION_JSON).content(json));
    }
}
