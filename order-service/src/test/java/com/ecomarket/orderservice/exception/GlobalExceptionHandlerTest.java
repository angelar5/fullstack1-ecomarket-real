package com.ecomarket.orderservice.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    @Test
    void handleException_ShouldReturnBadRequestWithDetails() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        Exception ex = new RuntimeException("Test error message");

        ResponseEntity<Map<String, Object>> response = handler.handle(ex);

        assertNotNull(response);
        assertEquals(400, response.getStatusCode().value());
        
        Map<String, Object> body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.get("status"));
        assertEquals("Bad Request", body.get("error"));
        assertEquals("Test error message", body.get("message"));
        assertNotNull(body.get("timestamp"));
    }
}
