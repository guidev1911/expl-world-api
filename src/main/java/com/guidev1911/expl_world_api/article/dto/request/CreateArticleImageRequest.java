package com.guidev1911.expl_world_api.article.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateArticleImageRequest(

        @NotBlank
        @Size(max = 500)
        String imageUrl,

        @Size(max = 255)
        String altText,

        @NotNull
        Integer displayOrder

) {
}