package com.pcv.algoritmos;

import com.pcv.model.Grafo;
import com.pcv.model.Individuo;

public interface Algoritmo {
    Individuo executar(Grafo grafo);
}