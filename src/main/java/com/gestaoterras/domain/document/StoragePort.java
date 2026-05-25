package com.gestaoterras.domain.document;

import org.springframework.web.multipart.MultipartFile;

public interface StoragePort {

    StoredFile store(String folder, MultipartFile file);

    byte[] read(String storagePath);
}

