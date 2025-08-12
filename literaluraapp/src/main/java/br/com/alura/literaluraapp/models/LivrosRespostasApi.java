package br.com.alura.literaluraapp.models;

import br.com.alura.literaluraapp.records.DadosLivro;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LivrosRespostasApi {


    @JsonAlias("results")
    List<DadosLivro> resultadoLivros;

    public List<DadosLivro> getResultadoLivros() {
        return resultadoLivros;
    }

    public void setResultadoLivros(List<DadosLivro> resultadoLivros) {

        this.resultadoLivros = resultadoLivros;
    }
}
