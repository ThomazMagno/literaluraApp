package br.com.alura.literaluraapp.records;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Media(
        @JsonAlias("image/jpeg") String imagem
) {
}
