package com.gamingportal.controller;

import com.gamingportal.model.Article;
import com.gamingportal.model.Comment;
import com.gamingportal.service.ArticleService;
import com.gamingportal.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CommentService commentService;

    public ArticleController(ArticleService articleService, CommentService commentService) {
        this.articleService = articleService;
        this.commentService = commentService;
    }

    @GetMapping("/article/{id}")
    public String articleDetails(@PathVariable Long id, Model model) {
        Article article = articleService.getPublishedArticleById(id);

        if (article == null) {
            return "redirect:/";
        }

        List<Article> relatedArticles =
                articleService.getRelatedPublishedArticles(article.getCategory(), article.getId());

        List<Comment> comments = commentService.getCommentsByArticle(article);

        model.addAttribute("article", article);
        model.addAttribute("relatedArticles", relatedArticles);
        model.addAttribute("comments", comments);

        return "article-details";
    }
}