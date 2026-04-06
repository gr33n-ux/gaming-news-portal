package com.gamingportal.repository;

import com.gamingportal.model.Article;
import com.gamingportal.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByArticleOrderByCreatedAtDesc(Article article);

    List<Comment> findTop20ByOrderByCreatedAtDesc();


    List<Comment> findAllByOrderByCreatedAtDesc();
}