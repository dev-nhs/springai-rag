package com.devnhs.springai.apps.ollama.rag.services;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface DocumentIndexService {

    void indexDocument(MultipartFile file) throws IOException;
}
