package com.catspace.backend.dto;

import com.catspace.backend.model.PostCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CatPostRequestDTO {
    @NotBlank(message = "Title cannot be blank")
    @Size(max = 100, message = "Title cannot exceed 100 character")
    private String title;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotBlank(message = "Breed details are required")
    private String breed;

    private String imageUrl;

    @NotNull(message = "Please select a category (ADOPTION, PREMIUM ,STREET_RESCUE")
    private PostCategory category;

    private BigDecimal price;
    private String location ;
    private Long userID;
}

