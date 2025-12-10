package com.pcv.algoritmos;

import com.pcv.model.Grafo;
import com.pcv.model.Individuo;

public class ForcaBruta implements Algoritmo {

    private double menorCusto;
    private int[] melhorCaminho;
    private int n;
    private int[][] matriz;

    @Override
    public Individuo executar(Grafo grafo) {
        this.n = grafo.getNumeroVertices();
        this.matriz = grafo.getMatrizAdjacencia();

        // Mantemos a heurística gulosa inicial para ajudar a podar ramos ruins
        // Isso faz o algoritmo ser EXATO, mas muito mais rápido que o fatorial puro
        calcularSolucaoInicialGulosa();

        boolean[] visitado = new boolean[n];
        int[] caminho = new int[n];

        caminho[0] = 0;
        visitado[0] = true;

        permutar(1, 0, visitado, caminho);

        if (melhorCaminho != null) {
            Individuo solucao = new Individuo(melhorCaminho);
            solucao.setCustoTotal(menorCusto);
            return solucao;
        }
        return null;
    }

    private void calcularSolucaoInicialGulosa() {
        boolean[] visitado = new boolean[n];
        int[] caminho = new int[n];
        double custoG = 0;
        int atual = 0;
        caminho[0] = 0; visitado[0] = true;

        for (int i = 1; i < n; i++) {
            int proximo = -1;
            int menorDist = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visitado[j] && matriz[atual][j] < menorDist) {
                    menorDist = matriz[atual][j];
                    proximo = j;
                }
            }
            if (proximo != -1) {
                visitado[proximo] = true;
                caminho[i] = proximo;
                custoG += menorDist;
                atual = proximo;
            }
        }
        custoG += matriz[atual][0];
        this.menorCusto = custoG;
        this.melhorCaminho = caminho.clone();
    }

    private void permutar(int nivel, double custoAtual, boolean[] visitado, int[] caminho) {
        // PODA: Se o custo atual já passou do melhor que temos, nem continua.
        // Isso economiza MUITO tempo sem perder a precisão.
        if (custoAtual >= menorCusto) {
            return;
        }

        if (nivel == n) {
            double custoTotal = custoAtual + matriz[caminho[n - 1]][caminho[0]];
            if (custoTotal < menorCusto) {
                menorCusto = custoTotal;
                melhorCaminho = caminho.clone();
            }
            return;
        }

        int anterior = caminho[nivel - 1];

        for (int i = 0; i < n; i++) {
            if (!visitado[i]) {
                // Só entra se houver conexão válida
                if (matriz[anterior][i] > 0 && matriz[anterior][i] < 999999) {
                    visitado[i] = true;
                    caminho[nivel] = i;

                    permutar(nivel + 1, custoAtual + matriz[anterior][i], visitado, caminho);

                    visitado[i] = false;
                }
            }
        }
    }
}