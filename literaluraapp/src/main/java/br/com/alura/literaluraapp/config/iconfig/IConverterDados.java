package br.com.alura.literaluraapp.config.iconfig;

public interface IConverterDados {

    <T> T converterDadosJsonAJava(String json , Class<T> clase);

    <T> T convertirDatosJsonAJava(String json, Class<T> clase);
}
