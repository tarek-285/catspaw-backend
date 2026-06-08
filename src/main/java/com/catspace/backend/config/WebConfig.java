package com.catspace.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration // ⚠️ VERY IMPORTANT: Tells Spring Boot to initialize these asset paths on startup
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Matches the exact target directory used in LocalFileStorageServiceImpl
        Path uploadDir = Paths.get("uploads");
        String uploadPath = uploadDir.toFile().getAbsolutePath();

        // FIXED: Changed /api/images/** to /api/image/** to perfectly match your storage service return path!
        registry.addResourceHandler("/api/image/**")
                .addResourceLocations("file:" + uploadPath + "/");
    }
}
