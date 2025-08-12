package br.com.alura.literaluraapp.config;

import br.com.alura.literaluraapp.config.iconfig.IConverterDados;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConverterDados implements IConverterDados {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T converterDadosJsonAJava(String json, Class<T> clase) {
        return null;
    }

    @Override
    public <T> T convertirDatosJsonAJava(String json, Class<T> clase) {
        try {
            return objectMapper.readValue(json, clase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
