package com.pcv.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Grafo {

    private int[][] matrizAdjacencia;
    private int numeroVertices;
    private static final int INFINITO = 999999; // Valor alto para representar "sem conexão"

    // --- GETTERS MANUAIS ---
    public int getNumeroVertices() {
        return numeroVertices;
    }

    public int[][] getMatrizAdjacencia() {
        return matrizAdjacencia;
    }
    // -----------------------

    public void carregarDeArquivo(File arquivo) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha = br.readLine();
            if (linha == null) throw new IOException("Arquivo vazio.");

            // Lê o número de vértices (primeira linha)
            inicializarGrafo(parseInteiroSeguro(linha));

            // Lê as linhas seguintes
            while ((linha = br.readLine()) != null) {
                parseLinha(linha);
            }
        }
    }

    public void carregarDeTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) return;

        String[] linhas = texto.trim().split("\\R");

        // A primeira linha é o número de vértices
        if (linhas.length > 0) {
            inicializarGrafo(parseInteiroSeguro(linhas[0]));

            for (int i = 1; i < linhas.length; i++) {
                parseLinha(linhas[i]);
            }
        }
    }

    private void inicializarGrafo(int n) {
        this.numeroVertices = n;
        this.matrizAdjacencia = new int[numeroVertices][numeroVertices];

        // Inicializa com INFINITO para evitar que conexões não lidas sejam consideradas custo 0
        for (int i = 0; i < numeroVertices; i++) {
            for (int j = 0; j < numeroVertices; j++) {
                if (i == j) {
                    matrizAdjacencia[i][j] = 0; // Distância pra si mesmo é 0
                } else {
                    matrizAdjacencia[i][j] = INFINITO;
                }
            }
        }
    }

    private void parseLinha(String linha) {
        linha = linha.trim();
        if (linha.isEmpty()) return;

        // Substitui traços estranhos (–) por hífen padrão (-)
        linha = linha.replace("–", "-");

        // Divide pelo PRIMEIRO espaço em branco (ignorando tabs ou múltiplos espaços)
        // Ex: "0 0-40; 1-50;" vira ["0", "0-40; 1-50;"]
        String[] partes = linha.split("\\s+", 2);

        if (partes.length < 2) return;

        try {
            int origem = Integer.parseInt(partes[0].trim());
            String conexoesStr = partes[1];

            // Divide por ";" para pegar os pares
            String[] pares = conexoesStr.split(";");

            for (String par : pares) {
                par = par.trim();
                if (par.isEmpty()) continue;

                // Divide pelo hífen
                String[] dadosAresta = par.split("-");
                if (dadosAresta.length >= 2) {
                    int destino = Integer.parseInt(dadosAresta[0].trim());
                    int peso = Integer.parseInt(dadosAresta[1].trim());

                    if (origem < numeroVertices && destino < numeroVertices) {
                        matrizAdjacencia[origem][destino] = peso;
                    }
                }
            }
        } catch (NumberFormatException e) {
            System.err.println("Erro ao ler linha: " + linha + " -> " + e.getMessage());
        }
    }

    // Método auxiliar para limpar strings antes de converter para int
    private int parseInteiroSeguro(String str) {
        // Remove tudo que não for dígito
        String limpa = str.replaceAll("[^0-9]", "");
        if (limpa.isEmpty()) return 0;
        return Integer.parseInt(limpa);
    }
}