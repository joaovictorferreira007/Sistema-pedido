package com.projeto.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ViaCepService {

    public static String buscarCidade(String cep) {

        try {

            URL url = new URL("https://viacep.com.br/ws/" + cep + "/json/");

            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");

            BufferedReader leitor = new BufferedReader(
                    new InputStreamReader(conexao.getInputStream())
            );

            StringBuilder resposta = new StringBuilder();
            String linha;

            while ((linha = leitor.readLine()) != null) {
                resposta.append(linha);
            }

            leitor.close();

            JsonObject json = JsonParser.parseString(resposta.toString()).getAsJsonObject();

            return json.get("localidade").getAsString();

        } catch (Exception e) {
            return "Cidade não encontrada";
        }
    }
}