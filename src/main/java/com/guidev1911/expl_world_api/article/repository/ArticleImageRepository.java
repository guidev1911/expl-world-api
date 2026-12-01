package com.guidev1911.expl_world_api.article.repository;

import com.guidev1911.expl_world_api.article.entity.ArticleImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ArticleImageRepository extends JpaRepository<ArticleImage, Long> {

    List<ArticleImage> findAllByArticleIdOrderByDisplayOrderAsc(Long articleId);

    Optional<ArticleImage> findByIdAndArticleId(Long id, Long articleId);
}