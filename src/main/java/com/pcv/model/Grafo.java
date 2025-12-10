package com.pcv.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Grafo {

    private int[][] matrizAdjacencia;
    private int numeroVertices;
    private static final int INFINITO = 999999;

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

            inicializarGrafo(parseInteiroSeguro(linha));

            while ((linha = br.readLine()) != null) {
                parseLinha(linha);
            }
        }
    }

    public void carregarDeTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) return;

        String[] linhas = texto.trim().split("\\R");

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

        linha = linha.replace("–", "-");

        String[] partes = linha.split("\\s+", 2);

        if (partes.length < 2) return;

        try {
            int origem = Integer.parseInt(partes[0].trim());
            String conexoesStr = partes[1];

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

    private int parseInteiroSeguro(String str) {
        String limpa = str.replaceAll("[^0-9]", "");
        if (limpa.isEmpty()) return 0;
        return Integer.parseInt(limpa);
    }
}