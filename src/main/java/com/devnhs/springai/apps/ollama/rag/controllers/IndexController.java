package com.devnhs.springai.apps.ollama.rag.controllers;

import com.devnhs.springai.apps.ollama.rag.services.DocumentIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/ai/rag")
@RequiredArgsConstructor
public class IndexController {

    private final DocumentIndexService documentIndexService;

    @PostMapping("/upload-pdf")
    public Map<String, String> uploadPdf(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Map.of("message", "file is empty");
        }
        if (file.getContentType() == null || !file.getContentType().startsWith("application/pdf")) {
            return Map.of("message", "invalid file type");
        }

        try{
            documentIndexService.indexDocument(file);
            return Map.of("message", "document indexed successfully");
        }catch (Exception e){
            return Map.of("message", "error al indexar el documento: " .concat(e.getMessage()));
        }
    }
}
