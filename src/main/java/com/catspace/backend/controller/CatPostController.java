package com.catspace.backend.controller;

import com.catspace.backend.dto.CatPostRequestDTO;
import com.catspace.backend.dto.CatPostResponseDTO;
import com.catspace.backend.model.PostCategory;
import com.catspace.backend.service.CatPostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/posts")
@CrossOrigin(origins = "http://localhost:5173")
public class CatPostController {
    private final CatPostService catPostService;
    @Autowired
    public CatPostController(CatPostService catPostService)
    {
        this.catPostService = catPostService;
    }
   @GetMapping("/recent")
   public List<CatPostResponseDTO> getRecentPostS()
   {
       return catPostService.getRecentPost();
   }
    @GetMapping
    public ResponseEntity<List<CatPostResponseDTO>> getAllPosts(@RequestBody(required = false) PostCategory category)
    {
        List<CatPostResponseDTO> posts = catPostService.getAllPosts(category);
        return ResponseEntity.ok(posts);
    }
    @GetMapping("user/{userId}")
    public ResponseEntity<List<CatPostResponseDTO>> getUserDashboardPost(@PathVariable Long userId)
    {
        System.out.println("User id "+userId);
      List<CatPostResponseDTO>  userPosts = catPostService.getUserPost(userId);
      return ResponseEntity.ok(userPosts);
    }


    @PostMapping
    public ResponseEntity<CatPostResponseDTO> createNewPost(@Valid @RequestBody CatPostRequestDTO requestDTO)
    {
        CatPostResponseDTO createdPost=catPostService.createPost(requestDTO);
        return new ResponseEntity<>(createdPost, HttpStatus.CREATED);
    }

    @PutMapping("/{postId}")
    public ResponseEntity<CatPostResponseDTO> updateListing(
            @PathVariable Long postId,@Valid @RequestBody CatPostRequestDTO catPostRequestDTO)
    {
        CatPostResponseDTO updatedPost = catPostService.updatePost(postId, catPostRequestDTO);
        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<String> deleteListing(
            @PathVariable Long postId, @RequestParam Long userId
    )
    {
        catPostService.deletePost(postId,userId);
        return ResponseEntity.ok("Listing successFully deleted");
    }





}
