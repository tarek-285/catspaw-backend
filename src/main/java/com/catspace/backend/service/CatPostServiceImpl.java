package com.catspace.backend.service;

import com.catspace.backend.dto.CatPostRequestDTO;
import com.catspace.backend.dto.CatPostResponseDTO;
import com.catspace.backend.exception.ResourceNotFoundException;
import com.catspace.backend.model.CatPost;
import com.catspace.backend.model.PostCategory;
import com.catspace.backend.model.User;
import com.catspace.backend.repository.CatPostRepository;
import com.catspace.backend.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatPostServiceImpl implements CatPostService{
    private final CatPostRepository catPostRepository;
    private final UserRepository userRepository;

    @Autowired
    public CatPostServiceImpl(CatPostRepository catPostRepository, UserRepository userRepository)
    {
        this.catPostRepository =catPostRepository;
        this.userRepository= userRepository;
    }

    @Override
    @Transactional
    public CatPostResponseDTO createPost(CatPostRequestDTO dto) {
        User user= userRepository.findById(dto.getUserID())
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id: "+ dto.getUserID()));
         CatPost demo =new CatPost();
        CatPost post = mapToCatPostEntity(dto,demo);
        post.setUser(user);

        CatPost savePost= catPostRepository.save(post);

       return mapToResponseDTO(savePost);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CatPostResponseDTO> getAllPosts(PostCategory category) {
       List<CatPost> posts;
       if(category!=null)
       {
          posts= catPostRepository.findByCategoryOrderByCreatedAtDesc(category);
       }
       else {
           posts= catPostRepository.findAllByOrderByCreatedAtDesc();
       }
        return posts.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CatPostResponseDTO> getUserPost(Long userId) {
        List<CatPost> posts= catPostRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return posts.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CatPostResponseDTO updatePost(Long postId, CatPostRequestDTO requestDTO) {
        CatPost existcatPost = catPostRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Cat post not found with id: " + postId));

        CatPost updatedPost= catPostRepository.save(mapToCatPostEntity(requestDTO,existcatPost));

        return mapToResponseDTO(updatedPost);
    }

    @Override
    @Transactional
    public void deletePost(Long postId, Long userId) {
        CatPost existingPost= catPostRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Cat post not found with this id: " + postId ));

       if(!existingPost.getUser().getId().equals(userId))
       {
           throw new IllegalArgumentException("You are not authorized tyo delete this post!");
       }
       catPostRepository.delete(existingPost);

    }

    @Override
    public CatPostResponseDTO getPostDetails(Long postId) {

        CatPost res= catPostRepository.findById(postId)
                .orElseThrow(()-> new RuntimeException("Cat post not found with this id "+postId));

        return mapToResponseDTO(res);
    }

    @Override
    public List<CatPostResponseDTO> getRecentPost() {
       List<CatPost> res= catPostRepository.findTop3ByOrderByCreatedAtAsc();
           return res.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
    }

    private CatPostResponseDTO mapToResponseDTO(CatPost post)
    {
        CatPostResponseDTO dto =new CatPostResponseDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setDescription(post.getDescription());
        dto.setBreed(post.getBreed());
        dto.setImageUrl(post.getImageUrl());
        dto.setCategory(post.getCategory());
        dto.setPrice(post.getPrice());
        dto.setLocation(post.getLocation());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setUpdatedAt(post.getUpdatedAt());
        dto.setAuthorId(post.getUser().getId());
        dto.setAuthorName(post.getUser().getUserName());
        dto.setAuthorEmail(post.getUser().getEmail());
        dto.setAuthorProfilePicture(post.getUser().getProfilePictureUrl());
        return dto;

    }
    private  CatPost mapToCatPostEntity(CatPostRequestDTO dto,CatPost post)
    {


        post.setTitle(dto.getTitle());
        post.setDescription(dto.getDescription());
        post.setBreed(dto.getBreed());
        post.setImageUrl(dto.getImageUrl());
        post.setCategory(dto.getCategory());
        post.setPrice(dto.getPrice());
        post.setLocation(dto.getLocation());
        return post;
    }

}
