package com.pcv.algoritmos;

import com.pcv.model.Grafo;
import com.pcv.model.Individuo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class AlgoritmoGenetico implements Algoritmo {

    public enum TipoMutacao {
        TROCA, INSERCAO, INVERSAO, MISTURA
    }

    private int tamanhoPopulacao = 100;
    private int numeroGeracoes = 1000;
    private double taxaMutacao = 0.05;
    private TipoMutacao tipoMutacao;
    private Random random = new Random();

    public AlgoritmoGenetico(TipoMutacao tipoMutacao) {
        this.tipoMutacao = tipoMutacao;
    }

    @Override
    public Individuo executar(Grafo grafo) {
        List<Individuo> populacao = inicializarPopulacao(grafo);
        Individuo melhorGlobal = populacao.get(0);

        for (int geracao = 0; geracao < numeroGeracoes; geracao++) {
            List<Individuo> novaPopulacao = new ArrayList<>();

            novaPopulacao.add(melhorGlobal.clonar());

            while (novaPopulacao.size() < tamanhoPopulacao) {
                Individuo pai1 = selecaoTorneio(populacao);
                Individuo pai2 = selecaoTorneio(populacao);

                Individuo filho = cruzamento(pai1, pai2);

                if (random.nextDouble() < taxaMutacao) {
                    aplicarMutacao(filho);
                }

                filho.avaliar(grafo);
                novaPopulacao.add(filho);
            }

            populacao = novaPopulacao;
            Collections.sort(populacao);

            if (populacao.get(0).getCustoTotal() < melhorGlobal.getCustoTotal()) {
                melhorGlobal = populacao.get(0).clonar();
            }
        }

        return melhorGlobal;
    }

    private List<Individuo> inicializarPopulacao(Grafo grafo) {
        List<Individuo> populacao = new ArrayList<>();
        for (int i = 0; i < tamanhoPopulacao; i++) {
            Individuo ind = Individuo.gerarAleatorio(grafo.getNumeroVertices());
            ind.avaliar(grafo);
            populacao.add(ind);
        }
        Collections.sort(populacao);
        return populacao;
    }

    private Individuo selecaoTorneio(List<Individuo> populacao) {
        int tamanhoTorneio = 5;
        Individuo melhor = null;
        for (int i = 0; i < tamanhoTorneio; i++) {
            Individuo ind = populacao.get(random.nextInt(populacao.size()));
            if (melhor == null || ind.getCustoTotal() < melhor.getCustoTotal()) {
                melhor = ind;
            }
        }
        return melhor;
    }

    private Individuo cruzamento(Individuo pai1, Individuo pai2) {
        int n = pai1.getGenes().length;
        int[] genesFilho = new int[n];
        boolean[] genePresente = new boolean[n];

        for(int i=0; i<n; i++) {
            genesFilho[i] = -1;
        }

        int ponto1 = random.nextInt(n);
        int ponto2 = random.nextInt(n);
        int inicio = Math.min(ponto1, ponto2);
        int fim = Math.max(ponto1, ponto2);

        for (int i = inicio; i <= fim; i++) {
            genesFilho[i] = pai1.getGenes()[i];
            genePresente[genesFilho[i]] = true;
        }

        int indiceFilho = (fim + 1) % n;
        int indicePai2 = (fim + 1) % n;

        while (indiceFilho != inicio) {
            int gene = pai2.getGenes()[indicePai2];
            if (!genePresente[gene]) {
                genesFilho[indiceFilho] = gene;
                genePresente[gene] = true;
                indiceFilho = (indiceFilho + 1) % n;
            }
            indicePai2 = (indicePai2 + 1) % n;
        }

        return new Individuo(genesFilho);
    }

    private void aplicarMutacao(Individuo individuo) {
        switch (tipoMutacao) {
            case TROCA -> Mutacao.troca(individuo, random);
            case INSERCAO -> Mutacao.insercao(individuo, random);
            case INVERSAO -> Mutacao.inversao(individuo, random);
            case MISTURA -> Mutacao.mistura(individuo, random);
        }
    }
}