package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosTarefa(@JsonAlias("title") String titulo,
                          @JsonAlias("completed") String completada,
                          @JsonAlias("id") int id,
                          @JsonAlias("userId") int userId) {
}
