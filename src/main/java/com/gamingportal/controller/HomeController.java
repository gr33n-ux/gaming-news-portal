package com.gamingportal.controller;

import com.gamingportal.model.Article;
import com.gamingportal.service.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final ArticleService articleService;

    public HomeController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "3") int size) {

        Article featuredArticle = articleService.getFeaturedPublishedArticle();

        Page<Article> articlePage = articleService.getRegularPublishedArticles(page, size);

        model.addAttribute("featuredArticle", featuredArticle);
        model.addAttribute("regularArticles", articlePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", articlePage.getTotalPages());
        model.addAttribute("pageSize", size);

        return "index";
    }
}