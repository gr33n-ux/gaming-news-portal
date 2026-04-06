package com.gamingportal.controller;

import com.gamingportal.model.Article;
import com.gamingportal.model.Category;
import com.gamingportal.service.ArticleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CategoryController {

    private final ArticleService articleService;

    public CategoryController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/news")
    public String newsPage(Model model,
                           @RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "3") int size) {
        return buildCategoryPage(model, Category.NEWS, "Vijesti", page, size);
    }

    @GetMapping("/reviews")
    public String reviewsPage(Model model,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "3") int size) {
        return buildCategoryPage(model, Category.REVIEWS, "Recenzije", page, size);
    }

    @GetMapping("/esports")
    public String esportsPage(Model model,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "3") int size) {
        return buildCategoryPage(model, Category.ESPORTS, "Esports", page, size);
    }

    @GetMapping("/guides")
    public String guidesPage(Model model,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "3") int size) {
        return buildCategoryPage(model, Category.GUIDES, "Vodiči", page, size);
    }

    private String buildCategoryPage(Model model, Category category, String pageTitle, int page, int size) {
        Page<Article> articlePage = articleService.getPublishedArticlesByCategory(category, page, size);

        model.addAttribute("pageTitle", pageTitle);
        model.addAttribute("articles", articlePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", articlePage.getTotalPages());
        model.addAttribute("pageSize", size);
        model.addAttribute("baseUrl", "/" + pageTitle.toLowerCase());

        return "category-page";
    }
}