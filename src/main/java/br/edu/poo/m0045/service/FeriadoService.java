package br.edu.poo.m0045.service;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FeriadoService {

    private static final String URL_BASE = "https://brasilapi.com.br/api/feriados/v1/";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    private final Gson gson = new Gson();

    public static class Feriado {
        private String date;
        private String name;

        public LocalDate getData() {
            return LocalDate.parse(date);
        }

        public String getNome() {
            return name;
        }
    }

    private HttpResponse<String> enviar(HttpRequest requisicao) throws IOException {
        try {
            return cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("A consulta de feriados foi interrompida.", e);
        } catch (IOException e) {
            throw new IOException("Sem conexão com a internet ou a API está fora do ar.", e);
        }
    }

    public List<Feriado> listarPorAno(int ano) throws IOException {
        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + ano))
                .timeout(Duration.ofSeconds(8))
                .GET()
                .build();

        HttpResponse<String> resposta = enviar(requisicao);
        if (resposta.statusCode() != 200) {
            throw new IOException("A API de feriados respondeu com o status " + resposta.statusCode() + ".");
        }

        try {
            Feriado[] feriados = gson.fromJson(resposta.body(), Feriado[].class);
            if (feriados == null) {
                throw new IOException("A API de feriados devolveu uma resposta vazia.");
            }
            return Arrays.asList(feriados);
        } catch (JsonSyntaxException e) {
            throw new IOException("Resposta inesperada da API de feriados.", e);
        }
    }

    public Optional<Feriado> buscarFeriado(LocalDate data) throws IOException {
        for (Feriado f : listarPorAno(data.getYear())) {
            if (f.getData().equals(data)) {
                return Optional.of(f);
            }
        }
        return Optional.empty();
    }
}