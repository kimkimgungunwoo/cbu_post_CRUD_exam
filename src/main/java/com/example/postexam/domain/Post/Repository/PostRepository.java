package com.example.postexam.domain.Post.Repository;

import com.example.postexam.domain.Post.Dto.PostDetail;
import com.example.postexam.domain.Post.Dto.PostInfo;
import com.example.postexam.domain.Post.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("""
    select new com.example.postexam.domain.Post.Dto.PostInfo(p.id,p.userId,p.title,p.createdAt) from Post p
""")
    List<PostInfo> getAllPostInfo();

    List<Post> findByTitleContaining(String title);

}
