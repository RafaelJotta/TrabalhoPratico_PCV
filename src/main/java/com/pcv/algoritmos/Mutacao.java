package com.pcv.algoritmos;

import com.pcv.model.Individuo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Mutacao {

    public static void troca(Individuo individuo, Random random) {
        int[] genes = individuo.getGenes();
        int n = genes.length;
        if (n < 2) return;

        int i = random.nextInt(n);
        int j = random.nextInt(n);
        while (i == j) {
            j = random.nextInt(n);
        }

        int temp = genes[i];
        genes[i] = genes[j];
        genes[j] = temp;
    }

    public static void insercao(Individuo individuo, Random random) {
        int[] genes = individuo.getGenes();
        int n = genes.length;
        if (n < 2) return;

        int origem = random.nextInt(n);
        int destino = random.nextInt(n);
        while (origem == destino) {
            destino = random.nextInt(n);
        }

        int valor = genes[origem];

        if (origem < destino) {
            System.arraycopy(genes, origem + 1, genes, origem, destino - origem);
        } else {
            System.arraycopy(genes, destino, genes, destino + 1, origem - destino);
        }
        genes[destino] = valor;
    }

    public static void inversao(Individuo individuo, Random random) {
        int[] genes = individuo.getGenes();
        int n = genes.length;
        if (n < 2) return;

        int i = random.nextInt(n);
        int j = random.nextInt(n);
        while (i == j) {
            j = random.nextInt(n);
        }

        int inicio = Math.min(i, j);
        int fim = Math.max(i, j);

        while (inicio < fim) {
            int temp = genes[inicio];
            genes[inicio] = genes[fim];
            genes[fim] = temp;
            inicio++;
            fim--;
        }
    }

    public static void mistura(Individuo individuo, Random random) {
        int[] genes = individuo.getGenes();
        int n = genes.length;
        if (n < 2) return;

        int i = random.nextInt(n);
        int j = random.nextInt(n);
        while (i == j) {
            j = random.nextInt(n);
        }

        int inicio = Math.min(i, j);
        int fim = Math.max(i, j);

        List<Integer> subLista = new ArrayList<>();
        for (int k = inicio; k <= fim; k++) {
            subLista.add(genes[k]);
        }

        Collections.shuffle(subLista, random);

        for (int k = 0; k < subLista.size(); k++) {
            genes[inicio + k] = subLista.get(k);
        }
    }
}