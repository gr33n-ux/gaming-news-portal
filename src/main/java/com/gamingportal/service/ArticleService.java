package com.gamingportal.service;

import com.gamingportal.model.Article;
import com.gamingportal.model.ArticleStatus;
import com.gamingportal.model.Category;
import com.gamingportal.repository.ArticleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public Page<Article> getAllPublishedArticles(int page, int size) {
        return articleRepository.findByStatusOrderByPublishedAtDesc(
                ArticleStatus.PUBLISHED,
                PageRequest.of(page, size)
        );
    }

    public Page<Article> getRegularPublishedArticles(int page, int size) {
        return articleRepository.findByFeaturedFalseAndStatusOrderByPublishedAtDesc(
                ArticleStatus.PUBLISHED,
                PageRequest.of(page, size)
        );
    }

    public Page<Article> getPublishedArticlesByCategory(Category category, int page, int size) {
        return articleRepository.findByCategoryAndStatusOrderByPublishedAtDesc(
                category,
                ArticleStatus.PUBLISHED,
                PageRequest.of(page, size)
        );
    }

    public Page<Article> searchPublishedArticlesByTitle(String keyword, int page, int size) {
        return articleRepository.findByTitleContainingIgnoreCaseAndStatusOrderByPublishedAtDesc(
                keyword,
                ArticleStatus.PUBLISHED,
                PageRequest.of(page, size)
        );
    }

    public List<Article> getRelatedPublishedArticles(Category category, Long currentArticleId) {
        return articleRepository.findTop4ByCategoryAndStatusAndIdNotOrderByPublishedAtDesc(
                category,
                ArticleStatus.PUBLISHED,
                currentArticleId
        );
    }

    public List<Article> getAllArticlesForAdmin() {
        return articleRepository.findAllByOrderByPublishedAtDesc();
    }

    public List<Article> getLatestTenArticlesForModeration() {
        return articleRepository.findTop10ByOrderByPublishedAtDesc();
    }

    public Article getFeaturedPublishedArticle() {
        return articleRepository.findFirstByFeaturedTrueAndStatus(ArticleStatus.PUBLISHED);
    }

    public void clearFeaturedFromAllArticles() {
        List<Article> featuredArticles = articleRepository.findByFeaturedTrue();

        for (Article article : featuredArticles) {
            article.setFeatured(false);
            articleRepository.save(article);
        }
    }

    public long getTotalArticlesCount() {
        return articleRepository.count();
    }

    public long getCountByCategory(Category category) {
        return articleRepository.countByCategory(category);
    }

    public List<Article> getLatestFiveArticles() {
        return articleRepository.findTop5ByOrderByPublishedAtDesc();
    }

    public Article saveArticle(Article article) {
        if (article.isFeatured()) {
            clearFeaturedFromAllArticles();
        }

        if (article.getStatus() == ArticleStatus.PUBLISHED && article.getPublishedAt() == null) {
            article.setPublishedAt(LocalDateTime.now());
        }

        return articleRepository.save(article);
    }

    public Article getArticleById(Long id) {
        return articleRepository.findById(id).orElse(null);
    }

    public Article getPublishedArticleById(Long id) {
        Article article = articleRepository.findById(id).orElse(null);

        if (article == null) {
            return null;
        }

        if (article.getStatus() != ArticleStatus.PUBLISHED) {
            return null;
        }

        return article;
    }

    public void deleteArticleById(Long id) {
        articleRepository.deleteById(id);
    }

    public void setFeaturedArticle(Long articleId) {
        Article article = getArticleById(articleId);

        if (article == null) {
            return;
        }

        clearFeaturedFromAllArticles();
        article.setFeatured(true);
        articleRepository.save(article);
    }
}