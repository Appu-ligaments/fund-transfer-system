package com.example.test;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.test.context.ActiveProfiles;

/**
 * Test configuration for integration tests
 */
@TestConfiguration
@ActiveProfiles("test")
public class TestConfig {
    
    // Add any test-specific beans here
    // Example:
    // @Bean
    // @Primary
    // public SomeService mockSomeService() {
    //     return new MockSomeService();
    // }
}
