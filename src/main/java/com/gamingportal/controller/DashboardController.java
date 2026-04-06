package com.gamingportal.controller;

import com.gamingportal.model.Category;
import com.gamingportal.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final ArticleService articleService;

    public DashboardController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/admin/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("totalArticles", articleService.getTotalArticlesCount());
        model.addAttribute("newsCount", articleService.getCountByCategory(Category.NEWS));
        model.addAttribute("reviewsCount", articleService.getCountByCategory(Category.REVIEWS));
        model.addAttribute("esportsCount", articleService.getCountByCategory(Category.ESPORTS));
        model.addAttribute("guidesCount", articleService.getCountByCategory(Category.GUIDES));
        model.addAttribute("latestArticles", articleService.getLatestFiveArticles());

        return "dashboard";
    }
}