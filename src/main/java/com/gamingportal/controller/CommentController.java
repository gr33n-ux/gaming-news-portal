package com.gamingportal.controller;

import com.gamingportal.model.Article;
import com.gamingportal.model.Comment;
import com.gamingportal.model.User;
import com.gamingportal.repository.UserRepository;
import com.gamingportal.service.ArticleService;
import com.gamingportal.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
public class CommentController {

    private final CommentService commentService;
    private final ArticleService articleService;
    private final UserRepository userRepository;

    public CommentController(CommentService commentService,
                             ArticleService articleService,
                             UserRepository userRepository) {
        this.commentService = commentService;
        this.articleService = articleService;
        this.userRepository = userRepository;
    }

    @PostMapping("/article/{id}/comment")
    public String addComment(@PathVariable Long id,
                             @RequestParam("content") String content,
                             Principal principal) {

        Article article = articleService.getPublishedArticleById(id);

        if (article == null) {
            return "redirect:/";
        }

        if (principal == null) {
            return "redirect:/login";
        }

        if (content == null || content.trim().isEmpty()) {
            return "redirect:/article/" + id;
        }

        User user = userRepository.findByUsername(principal.getName());

        if (user == null) {
            return "redirect:/login";
        }

        Comment comment = new Comment();
        comment.setContent(content.trim());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setArticle(article);
        comment.setUser(user);

        commentService.saveComment(comment);

        return "redirect:/article/" + id;
    }

    @PostMapping("/admin/comments/delete/{commentId}")
    public String deleteComment(@PathVariable Long commentId,
                                @RequestParam("articleId") Long articleId) {

        Comment comment = commentService.getCommentById(commentId);

        if (comment != null) {
            commentService.deleteCommentById(commentId);
        }

        return "redirect:/article/" + articleId;
    }
}