package com.felixgroupe.alpesnews_backend.repository;

import com.felixgroupe.alpesnews_backend.entity.Article;
import com.felixgroupe.alpesnews_backend.enums.ArticleCategory;
import com.felixgroupe.alpesnews_backend.enums.ArticleStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    Page<Article> findByStatus(ArticleStatus status, Pageable pageable);

    Page<Article> findByStatusAndCategory(ArticleStatus status, ArticleCategory category, Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.status = 'PUBLISHED' AND " +
            "(LOWER(a.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(a.content) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Article> searchPublishedArticles(@Param("search") String search, Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.status = 'PUBLISHED' AND a.highlight = true " +
            "ORDER BY a.publishedAt DESC")
    List<Article> findHighlightedArticles(Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.status = 'PUBLISHED' ORDER BY a.publishedAt DESC")
    Page<Article> findLatestPublished(Pageable pageable);
}
