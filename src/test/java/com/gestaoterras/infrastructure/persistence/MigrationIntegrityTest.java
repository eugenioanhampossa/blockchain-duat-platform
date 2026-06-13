package com.gestaoterras.infrastructure.persistence;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.zip.CRC32;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MigrationIntegrityTest {

    private static final Path MIGRATION_DIRECTORY = Path.of("src", "main", "resources", "db", "migration");

    private static final Map<String, Integer> EXPECTED_CHECKSUMS = Map.of(
            "V1__create_core_schema.sql", 1719987719,
            "V2__increase_duat_coordenadas_length.sql", -284112517,
            "V3__add_duat_identity_fields.sql", 593638735,
            "V4__add_duat_nuit_uniqueness.sql", 874993667,
            "V5__normalize_duat_citizen.sql", 1962299394,
            "V6__duat_number_as_string.sql", -1653430504
    );

    @Test
    void shouldKeepAppliedMigrationsImmutable() throws IOException {
        Map<String, Integer> actualChecksums = new TreeMap<>();

        try (var migrations = Files.list(MIGRATION_DIRECTORY)) {
            migrations.filter(path -> path.getFileName().toString().endsWith(".sql"))
                    .forEach(path -> actualChecksums.put(path.getFileName().toString(), checksum(path)));
        }

        assertEquals(Set.copyOf(EXPECTED_CHECKSUMS.keySet()), Set.copyOf(actualChecksums.keySet()));
        assertEquals(new TreeMap<>(EXPECTED_CHECKSUMS), actualChecksums);
    }

    private static int checksum(Path migration) {
        CRC32 crc32 = new CRC32();
        try {
            for (String line : Files.readAllLines(migration, StandardCharsets.UTF_8)) {
                crc32.update(line.getBytes(StandardCharsets.UTF_8));
            }
            return (int) crc32.getValue();
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to calculate migration checksum for " + migration, exception);
        }
    }
}
