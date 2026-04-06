package com.gamingportal.controller;

import com.gamingportal.config.FileUploadProperties;
import com.gamingportal.model.Article;
import com.gamingportal.model.ArticleStatus;
import com.gamingportal.model.Category;
import com.gamingportal.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class AdminController {

    private final ArticleService articleService;
    private final FileUploadProperties fileUploadProperties;

    public AdminController(ArticleService articleService, FileUploadProperties fileUploadProperties) {
        this.articleService = articleService;
        this.fileUploadProperties = fileUploadProperties;
    }

    @GetMapping("/admin/articles")
    public String showAdminArticles(Model model) {
        model.addAttribute("articles", articleService.getAllArticlesForAdmin());
        model.addAttribute("featuredArticle", articleService.getFeaturedPublishedArticle());
        return "admin-articles";
    }

    @GetMapping("/admin/articles/new")
    public String showArticleForm(Model model) {
        Article article = new Article();
        article.setStatus(ArticleStatus.DRAFT);

        model.addAttribute("article", article);
        model.addAttribute("categories", Category.values());
        model.addAttribute("statuses", ArticleStatus.values());
        model.addAttribute("formAction", "/admin/articles/save");
        model.addAttribute("formTitle", "Add New Article");
        return "article-form";
    }

    @PostMapping("/admin/articles/save")
    public String saveArticle(@ModelAttribute Article article,
                              @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        if (!imageFile.isEmpty()) {
            String imagePath = saveImage(imageFile);
            article.setImageUrl(imagePath);
        }

        articleService.saveArticle(article);
        return "redirect:/admin/articles";
    }

    @GetMapping("/admin/articles/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Article article = articleService.getArticleById(id);

        if (article == null) {
            return "redirect:/admin/articles";
        }

        model.addAttribute("article", article);
        model.addAttribute("categories", Category.values());
        model.addAttribute("statuses", ArticleStatus.values());
        model.addAttribute("formAction", "/admin/articles/update/" + id);
        model.addAttribute("formTitle", "Edit Article");
        return "article-form";
    }

    @PostMapping("/admin/articles/update/{id}")
    public String updateArticle(@PathVariable Long id,
                                @ModelAttribute Article updatedArticle,
                                @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        Article existingArticle = articleService.getArticleById(id);

        if (existingArticle == null) {
            return "redirect:/admin/articles";
        }

        existingArticle.setTitle(updatedArticle.getTitle());
        existingArticle.setSummary(updatedArticle.getSummary());
        existingArticle.setContent(updatedArticle.getContent());
        existingArticle.setAuthor(updatedArticle.getAuthor());
        existingArticle.setCategory(updatedArticle.getCategory());
        existingArticle.setFeatured(updatedArticle.isFeatured());
        existingArticle.setStatus(updatedArticle.getStatus());

        if (!imageFile.isEmpty()) {
            String imagePath = saveImage(imageFile);
            existingArticle.setImageUrl(imagePath);
        }

        articleService.saveArticle(existingArticle);

        return "redirect:/admin/articles";
    }

    @GetMapping("/admin/articles/delete/{id}")
    public String deleteArticle(@PathVariable Long id) {
        articleService.deleteArticleById(id);
        return "redirect:/admin/articles";
    }

    @PostMapping("/admin/articles/feature/{id}")
    public String setFeaturedArticle(@PathVariable Long id) {
        articleService.setFeaturedArticle(id);
        return "redirect:/admin/articles";
    }

    private String saveImage(MultipartFile imageFile) throws IOException {
        String uploadDir = fileUploadProperties.getUploadDir();

        Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String originalFilename = imageFile.getOriginalFilename();
        String fileExtension = "";

        if (originalFilename != null && originalFilename.contains(".")) {
            fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        }

        String uniqueFileName = UUID.randomUUID() + fileExtension;
        Path filePath = uploadPath.resolve(uniqueFileName);

        Files.copy(imageFile.getInputStream(), filePath);

        return "/uploads/" + uniqueFileName;
    }
}