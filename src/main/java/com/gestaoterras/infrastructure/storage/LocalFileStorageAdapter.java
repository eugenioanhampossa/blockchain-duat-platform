package com.gestaoterras.infrastructure.storage;

import com.gestaoterras.domain.document.StoragePort;
import com.gestaoterras.domain.document.StoredFile;
import com.gestaoterras.domain.exception.StorageException;
import com.gestaoterras.infrastructure.configuration.ApplicationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class LocalFileStorageAdapter implements StoragePort {

    private final Path basePath;

    public LocalFileStorageAdapter(ApplicationProperties applicationProperties) {
        this.basePath = Paths.get(applicationProperties.storage().basePath()).toAbsolutePath().normalize();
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
            return new StoredFile(storedFilename, targetFile.toString(), bytes);
        } catch (IOException ex) {
            throw new StorageException("Failed to store file", ex);
        }
    }

    @Override
    public byte[] read(String storagePath) {
        try {
            return Files.readAllBytes(Path.of(storagePath));
        } catch (IOException ex) {
            throw new StorageException("Failed to read file", ex);
        }
    }
}

