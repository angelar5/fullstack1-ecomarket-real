package com.ecomarket.gatewayservice;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

import static org.mockito.Mockito.mockStatic;

class GatewayServiceApplicationTests {

    @Test
    void contextLoads() {
        GatewayServiceApplication app = new GatewayServiceApplication();
        org.junit.jupiter.api.Assertions.assertNotNull(app);
    }
    
    @Test
    void main() {
        try (MockedStatic<SpringApplication> mocked = mockStatic(SpringApplication.class)) {
            GatewayServiceApplication.main(new String[]{});
            mocked.verify(() -> SpringApplication.run(GatewayServiceApplication.class, new String[]{}));
        }
    }
}
