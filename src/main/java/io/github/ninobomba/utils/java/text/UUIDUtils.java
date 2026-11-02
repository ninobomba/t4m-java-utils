package io.github.ninobomba.utils.java.text;

import java.util.Optional;
import java.util.UUID;

public final class UUIDUtils {

    private UUIDUtils() {
        // Utility class
    }

    public static Optional<UUID> toUUID(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(UUID.fromString(id.trim()));
        } catch (IllegalArgumentException ex) {
            return Optional.empty();
        }
    }

}