package com.catspace.backend.dto;

import com.catspace.backend.model.PostCategory;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CatPostResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String breed;
    private String imageUrl;
    private PostCategory category;
    private BigDecimal price;
    private String location ;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long authorId;
    private String authorName;
    private String authorEmail;
    private String authorProfilePicture;
}
