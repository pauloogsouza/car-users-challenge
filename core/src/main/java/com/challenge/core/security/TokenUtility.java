package com.challenge.core.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class TokenUtility {

    private final JwtEncoder encoder;

    @Value("${jwt.expiry.duration}")
    private Duration expiryTime;

    public String generate(final UserDetailsImpl impl) {
        var currentInstant = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("car-users-app")
                .issuedAt(currentInstant)
                .expiresAt(currentInstant.plus(expiryTime))
                .subject(impl.getLogin())
                .claim("id", impl.getId())
                .claim("first_name", impl.getFirstName())
                .claim("last_name", impl.getLastName())
                .claim("e-mail", impl.getEmail())
                .claim("phone", impl.getPhone())
                .build();

        return encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}
