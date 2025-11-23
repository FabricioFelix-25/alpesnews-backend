package com.felixgroupe.alpesnews_backend.dto.request;

import com.felixgroupe.alpesnews_backend.enums.ArticleCategory;
import com.felixgroupe.alpesnews_backend.enums.ArticleStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ArticleRequestDTO {

    @NotBlank(message = "Título é obrigatório")
    @Size(max = 500, message = "Título deve ter no máximo 500 caracteres")
    private String title;

    @Size(max = 500, message = "Subtítulo deve ter no máximo 500 caracteres")
    private String subtitle;

    @NotBlank(message = "Conteúdo é obrigatório")
    private String content;

    @NotNull(message = "Categoria é obrigatória")
    private ArticleCategory category;

    private String tags;

    private String coverImageUrl;

    private Boolean aiGenerated = false;

    private Boolean humanReviewed = false;

    @NotNull(message = "Status é obrigatório")
    private ArticleStatus status;

    private Boolean highlight = false;

    private Integer readTimeMinutes;
}