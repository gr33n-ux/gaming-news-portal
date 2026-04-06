package com.gamingportal.service;

import com.gamingportal.model.Article;
import com.gamingportal.model.Comment;
import com.gamingportal.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public List<Comment> getCommentsByArticle(Article article) {
        return commentRepository.findByArticleOrderByCreatedAtDesc(article);
    }


    public List<Comment> getLatestComments() {
        return commentRepository.findAllByOrderByCreatedAtDesc();
    }

    public Comment saveComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public Comment getCommentById(Long id) {
        return commentRepository.findById(id).orElse(null);
    }

    public void deleteCommentById(Long id) {
        commentRepository.deleteById(id);
    }
}