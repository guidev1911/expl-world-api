
package com.guidev1911.expl_world_api.article.controller;

import com.guidev1911.expl_world_api.article.dto.request.CreateArticleImageRequest;
import com.guidev1911.expl_world_api.article.dto.response.ArticleImageResponse;
import com.guidev1911.expl_world_api.article.service.ArticleImageService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/articles/{articleId}/images")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ArticleImageController {

    private final ArticleImageService articleImageService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleImageResponse create(
            @PathVariable Long articleId,
            @Valid @RequestBody CreateArticleImageRequest request
    ) {
        return articleImageService.create(articleId, request);
    }

    @GetMapping
    public List<ArticleImageResponse> findAll(
            @PathVariable Long articleId
    ) {
        return articleImageService.findAllByArticle(articleId);
    }

    @DeleteMapping("/{imageId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long articleId,
            @PathVariable Long imageId
    ) {
        articleImageService.delete(articleId, imageId);
    }
}
