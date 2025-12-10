package com.pcv.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Individuo implements Comparable<Individuo> {

    private int[] genes; // Sequência de cidades visitadas (Permutação)
    private double custoTotal; // O "Fitness"

    // --- GETTERS E SETTERS MANUAIS ---
    public int[] getGenes() {
        return genes;
    }

    public double getCustoTotal() {
        return custoTotal;
    }

    public void setCustoTotal(double custoTotal) {
        this.custoTotal = custoTotal;
    }
    // ---------------------------------

    public Individuo(int numeroCidades) {
        this.genes = new int[numeroCidades];
        this.custoTotal = Double.MAX_VALUE;
    }

    public Individuo(int[] genes) {
        this.genes = genes;
        this.custoTotal = Double.MAX_VALUE;
    }

    public static Individuo gerarAleatorio(int numeroCidades) {
        List<Integer> cidades = new ArrayList<>();
        for (int i = 0; i < numeroCidades; i++) {
            cidades.add(i);
        }
        Collections.shuffle(cidades);

        int[] genes = new int[numeroCidades];
        for (int i = 0; i < numeroCidades; i++) {
            genes[i] = cidades.get(i);
        }

        return new Individuo(genes);
    }

    public void avaliar(Grafo grafo) {
        double soma = 0;
        int[][] matriz = grafo.getMatrizAdjacencia();
        int n = genes.length;

        for (int i = 0; i < n - 1; i++) {
            int origem = genes[i];
            int destino = genes[i + 1];
            soma += matriz[origem][destino];
        }

        int ultima = genes[n - 1];
        int primeira = genes[0];
        soma += matriz[ultima][primeira];

        this.custoTotal = soma;
    }

    public Individuo clonar() {
        int[] novosGenes = new int[this.genes.length];
        System.arraycopy(this.genes, 0, novosGenes, 0, this.genes.length);
        Individuo clone = new Individuo(novosGenes);
        clone.setCustoTotal(this.custoTotal);
        return clone;
    }

    @Override
    public int compareTo(Individuo outro) {
        return Double.compare(this.custoTotal, outro.custoTotal);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int gene : genes) {
            sb.append(gene).append("-");
        }
        if (genes.length > 0) sb.append(genes[0]);
        return sb.toString();
    }
}