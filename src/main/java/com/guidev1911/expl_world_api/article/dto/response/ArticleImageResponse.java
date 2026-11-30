package com.guidev1911.expl_world_api.article.dto.response;

public record ArticleImageResponse(
        Long id,
        String imageUrl,
        String altText,
        Integer displayOrder
) {
}