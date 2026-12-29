package org.core.api.application.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordHasher {
    private final String pepper;
    private final Argon2PasswordEncoder encoder;

    public PasswordHasher(
            @Value("${app.security.pepper}") String pepper
    ) {
        if (pepper == null || pepper.isBlank()) {
            throw new IllegalStateException("Pepper must be configured!");
        }
        this.pepper = pepper;
        this.encoder = new Argon2PasswordEncoder(
                16,     // salt length (bytes)
                32,     // hash length (bytes)
                1,      // parallelism
                65536,  // memory (KB) > 64 MB
                3       // iterations
        );
    }

    public String hash(String rawPassword) {
        String toHash = rawPassword + pepper;
        return encoder.encode(toHash);
    }

    public boolean verify(String rawPassword, String hashed) {
        String toVerify = rawPassword + pepper;
        return encoder.matches(toVerify, hashed);
    }
}