
package com.guidev1911.expl_world_api.article.service;

import com.guidev1911.expl_world_api.article.dto.request.CreateArticleImageRequest;
import com.guidev1911.expl_world_api.article.dto.response.ArticleImageResponse;
import com.guidev1911.expl_world_api.article.entity.Article;
import com.guidev1911.expl_world_api.article.entity.ArticleImage;
import com.guidev1911.expl_world_api.article.repository.ArticleImageRepository;
import com.guidev1911.expl_world_api.article.repository.ArticleRepository;
import com.guidev1911.expl_world_api.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleImageService {

    private final ArticleImageRepository articleImageRepository;
    private final ArticleRepository articleRepository;

    @Transactional
    public ArticleImageResponse create(
            Long articleId,
            CreateArticleImageRequest request
    ) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Article not found"));

        ArticleImage image = ArticleImage.builder()
                .imageUrl(request.imageUrl().trim())
                .altText(request.altText())
                .displayOrder(request.displayOrder())
                .article(article)
                .build();

        return toResponse(articleImageRepository.save(image));
    }

    @Transactional(readOnly = true)
    public List<ArticleImageResponse> findAllByArticle(Long articleId) {

        if (!articleRepository.existsById(articleId)) {
            throw new ResourceNotFoundException("Article not found");
        }

        return articleImageRepository
                .findAllByArticleIdOrderByDisplayOrderAsc(articleId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public void delete(Long articleId, Long imageId) {

        ArticleImage image = articleImageRepository
                .findByIdAndArticleId(imageId, articleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Article image not found"));

        articleImageRepository.delete(image);
    }

    private ArticleImageResponse toResponse(ArticleImage image) {
        return new ArticleImageResponse(
                image.getId(),
                image.getImageUrl(),
                image.getAltText(),
                image.getDisplayOrder()
        );
    }
}
