package com.infiproton.ai.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class PIIRedactionServiceTest {

    @Autowired
    private PIIRedactionService piiRedactionService;

    @Test
    void shouldRedactSensitiveInformation() {
        String request = """
                I am traveling from Bangalore to Tokyo.

                Find me the best available flights.

                Here are my details:

                Email: john.doe@atlascorp.com
                Phone: +919876543210
                Passport Number (if required): M1234567
                """;

        String sanitized = piiRedactionService.sanitize(request);
        assertThat(sanitized).contains("***@atlascorp.com");
        assertThat(sanitized).contains("******3210");
        assertThat(sanitized).contains("M******");

    }
}
