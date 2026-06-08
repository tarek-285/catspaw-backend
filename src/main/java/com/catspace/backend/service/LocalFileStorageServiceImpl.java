package com.catspace.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class LocalFileStorageServiceImpl implements FileStorageService{
    private final Path fileStorageLocation = Paths.get("uploads").toAbsolutePath().normalize();

    public LocalFileStorageServiceImpl()
    {
        try {
            Files.createDirectories(this.fileStorageLocation);
        }
        catch (Exception ex)
        {
            throw new RuntimeException("Could not create the directory whre uploaded file will be stored. ",ex);
        }
    }

    @Override
    public String storeFile(MultipartFile file) {
        String orginalFileName= StringUtils.cleanPath(file.getOriginalFilename());
        try {
            if(orginalFileName.contains("..")){
                throw new IllegalArgumentException("Invalidd path sequence");
            }
            String fileExtension = orginalFileName.substring(orginalFileName.lastIndexOf("."));
            String uniqueFileName = UUID.randomUUID().toString()+ fileExtension;
            Path targetLocation = this.fileStorageLocation.resolve(uniqueFileName);
            Files.copy(file.getInputStream(),targetLocation, StandardCopyOption.REPLACE_EXISTING);
            return "/api/image/"+uniqueFileName;


        }catch (IOException ex)
        {
            throw new RuntimeException("Could not store file "+orginalFileName+ "Please try again !",ex);
        }

    }
}
