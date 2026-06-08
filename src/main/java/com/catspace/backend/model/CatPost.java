package com.catspace.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name= "cat_posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CatPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false,columnDefinition ="TEXT")
    private String description;

    @Column(nullable = false)
    private String breed;
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "category")
    private PostCategory category;

    private BigDecimal price ;

    private String location;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @PrePersist
    protected void onCreate()
    {
        this.createdAt= LocalDateTime.now();
        this.updatedAt= LocalDateTime.now();
    }
    @PostUpdate
    protected void onUpdate()
    {
        this.updatedAt= LocalDateTime.now();
    }


}
