package br.com.alura.literaluraapp.records;

import com.fasterxml.jackson.annotation.JsonAlias;

import javax.print.attribute.standard.Media;
import java.util.List;

public record DadosLivro(

        @JsonAlias("id") Long livroId,
        @JsonAlias("title") String titulo,
        @JsonAlias("authors") List<Autor> autor, //@JsonAlias("authors") List<Author> authors,
        @JsonAlias("subjects")  List<String> genero,
        @JsonAlias("languages") List<String> idioma,
        @JsonAlias("formats") Formats formats, // @JsonAlias("formats") Formats formatos,
        @JsonAlias("download_count") Long quantidadeDownload
) {
}
