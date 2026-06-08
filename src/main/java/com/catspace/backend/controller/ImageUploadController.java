package com.catspace.backend.controller;

import com.catspace.backend.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("api/media")
@CrossOrigin(origins = "http://localhost:5173")
public class ImageUploadController {
    private final FileStorageService fileStorageService;
    @Autowired
    public ImageUploadController(FileStorageService fileStorageService)
    {
        this.fileStorageService=fileStorageService;
    }
    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(@RequestParam("file")MultipartFile file)
    {
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return ResponseEntity.badRequest().body("Only image files (PNG/JPEG) are allowed!");
        }

        String fileUrl = fileStorageService.storeFile(file);
        return ResponseEntity.ok(Map.of("imageUrl", fileUrl));
    }



}
