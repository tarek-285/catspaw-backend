package com.catspace.backend.repository;

import com.catspace.backend.model.CatPost;
import com.catspace.backend.model.PostCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CatPostRepository extends JpaRepository<CatPost,Long> {
    List<CatPost> findByCategoryOrderByCreatedAtDesc(PostCategory category);
    List<CatPost> findAllByOrderByCreatedAtDesc();
    List<CatPost> findTop3ByOrderByCreatedAtAsc();
    List<CatPost> findByUserIdOrderByCreatedAtDesc(Long userId);
}
