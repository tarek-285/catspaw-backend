package com.catspace.backend.service;

import com.catspace.backend.dto.CatPostRequestDTO;
import com.catspace.backend.dto.CatPostResponseDTO;
import com.catspace.backend.model.PostCategory;

import java.util.List;

public interface CatPostService {
    CatPostResponseDTO createPost(CatPostRequestDTO requestDTO);
    List<CatPostResponseDTO> getAllPosts(PostCategory category);
    List<CatPostResponseDTO> getUserPost(Long userId);
    CatPostResponseDTO updatePost(Long postId, CatPostRequestDTO requestDTO);
    void deletePost(Long postId, Long userId);
    CatPostResponseDTO getPostDetails(Long postId);
    List<CatPostResponseDTO> getRecentPost();
}
