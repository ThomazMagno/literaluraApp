package br.com.alura.literaluraapp.records;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Formats(
        @JsonProperty("image/jpeg") String imagemJpeg) {
}
