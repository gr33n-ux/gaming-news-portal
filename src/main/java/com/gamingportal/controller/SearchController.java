package com.gamingportal.controller;

import com.gamingportal.model.Article;
import com.gamingportal.service.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchController {

    private final ArticleService articleService;

    public SearchController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/search")
    public String searchArticles(@RequestParam(name = "keyword", required = false) String keyword,
                                 @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "3") int size,
                                 Model model) {

        if (keyword == null || keyword.trim().isEmpty()) {
            Page<Article> articlePage = articleService.getAllPublishedArticles(page, size);

            model.addAttribute("keyword", "");
            model.addAttribute("articles", articlePage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", articlePage.getTotalPages());
            model.addAttribute("pageSize", size);

            return "search-results";
        }

        Page<Article> articlePage = articleService.searchPublishedArticlesByTitle(keyword.trim(), page, size);

        model.addAttribute("keyword", keyword.trim());
        model.addAttribute("articles", articlePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", articlePage.getTotalPages());
        model.addAttribute("pageSize", size);

        return "search-results";
    }
}