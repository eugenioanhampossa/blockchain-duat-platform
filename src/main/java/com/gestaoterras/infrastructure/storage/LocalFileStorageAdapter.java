package com.gestaoterras.infrastructure.storage;

import com.gestaoterras.domain.document.StoragePort;
import com.gestaoterras.domain.document.StoredFile;
import com.gestaoterras.domain.exception.StorageException;
import com.gestaoterras.infrastructure.configuration.ApplicationProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class LocalFileStorageAdapter implements StoragePort {

    private final ApplicationProperties applicationProperties;
    private Path basePath;

    @PostConstruct
    void initialize() {
        try {
            basePath = Paths.get(applicationProperties.storage().basePath()).toAbsolutePath().normalize();
            Files.createDirectories(basePath);
            log.info("Initialized local storage at {}", basePath);
        } catch (IOException ex) {
            log.error("Failed to initialize storage path from configuration", ex);
            throw new StorageException("Failed to initialize storage", ex);
        }
    }

    @Override
    public StoredFile store(String folder, MultipartFile file) {
        try {
            Path targetDirectory = basePath.resolve(folder).normalize();
            Files.createDirectories(targetDirectory);
            String originalFilename = file.getOriginalFilename() == null ? "file" : file.getOriginalFilename();
            String storedFilename = UUID.randomUUID() + "-" + originalFilename.replaceAll("[^a-zA-Z0-9._-]", "_");
            Path targetFile = targetDirectory.resolve(storedFilename).normalize();
            byte[] bytes = file.getBytes();
            Files.write(targetFile, bytes);
            log.info("Stored file originalFilename={} storedFilename={} targetFile={}", originalFilename, storedFilename, targetFile);
            return new StoredFile(storedFilename, targetFile.toString(), bytes);
        } catch (IOException ex) {
            log.error("Failed to store file in folder={}", folder, ex);
            throw new StorageException("Failed to store file", ex);
        }
    }

    @Override
    public byte[] read(String storagePath) {
        try {
            log.debug("Reading stored file from {}", storagePath);
            return Files.readAllBytes(Path.of(storagePath));
        } catch (IOException ex) {
            log.error("Failed to read file from {}", storagePath, ex);
            throw new StorageException("Failed to read file", ex);
        }
    }
}

