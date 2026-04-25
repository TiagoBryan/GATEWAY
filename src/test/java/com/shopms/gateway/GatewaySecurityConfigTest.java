package com.shopms.gateway;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

@SpringBootTest
class GatewaySecurityConfigTest {

    @Autowired
    private ReactiveJwtDecoder jwtDecoder;

    @Test
    void shouldLoadJwtDecoderBean() {
        assertThat(jwtDecoder).isNotNull();
    }
}
