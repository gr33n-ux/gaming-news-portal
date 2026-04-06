package com.gamingportal.repository;

import com.gamingportal.model.Article;
import com.gamingportal.model.ArticleStatus;
import com.gamingportal.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    Page<Article> findByStatusOrderByPublishedAtDesc(ArticleStatus status, Pageable pageable);

    Page<Article> findByCategoryAndStatusOrderByPublishedAtDesc(Category category, ArticleStatus status, Pageable pageable);

    Page<Article> findByTitleContainingIgnoreCaseAndStatusOrderByPublishedAtDesc(String keyword, ArticleStatus status, Pageable pageable);

    List<Article> findTop4ByCategoryAndStatusAndIdNotOrderByPublishedAtDesc(Category category, ArticleStatus status, Long id);

    Article findFirstByFeaturedTrueAndStatus(ArticleStatus status);

    List<Article> findByFeaturedTrue();

    long countByCategory(Category category);

    List<Article> findTop5ByOrderByPublishedAtDesc();

    List<Article> findTop10ByOrderByPublishedAtDesc();

    List<Article> findTop10ByStatusOrderByPublishedAtDesc(ArticleStatus status);

    Page<Article> findByFeaturedFalseAndStatusOrderByPublishedAtDesc(ArticleStatus status, Pageable pageable);

    List<Article> findAllByOrderByPublishedAtDesc();
}