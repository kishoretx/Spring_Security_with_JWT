package com.demo.security;

import com.demo.security.security.JwtTokenProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JwtTokenProviderTest {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Test
    void generate_and_validate_token() {
        String token = jwtTokenProvider.generateToken("testuser");
        assertNotNull(token);
        assertTrue(jwtTokenProvider.validateToken(token));
    }

    @Test
    void extract_username_from_token() {
        String token = jwtTokenProvider.generateToken("alice");
        assertEquals("alice", jwtTokenProvider.getUsernameFromToken(token));
    }

    @Test
    void invalid_token_fails_validation() {
        assertFalse(jwtTokenProvider.validateToken("invalid.token.here"));
    }
}
