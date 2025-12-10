# Relatório Técnico: Otimização do Caixeiro Viajante (PCV)

**Aluno:** Rafael Jotta Sobrinho

Este documento detalha a implementação e análise de desempenho de algoritmos para resolução do Problema do Caixeiro Viajante (TSP). O projeto compara uma abordagem exata (**Força Bruta Otimizada**) contra uma abordagem meta-heurística (**Algoritmo Genético**) utilizando JavaFX.

---

## 🛠️ Metodologia de Teste

Para garantir a confiabilidade dos dados (visto que o Algoritmo Genético é estocástico), a seguinte metodologia foi aplicada para **cada uma das 4 mutações** (Troca, Inserção, Inversão, Mistura):

1.  O algoritmo foi executado **10 vezes** para cada cenário.
2.  Foram registrados o **Melhor Custo** (Menor valor) e o **Pior Custo** (Maior valor) para demonstrar a estabilidade.
3.  O tempo de execução foi registrado.

---

## 📍 Cenário 1: 10 Cidades (Baixa Complexidade)

Neste cenário, a **Força Bruta** consegue encontrar o ótimo global rapidamente, servindo de gabarito.

### 1. Gabarito (Força Bruta)
> **![img.png](relatorio/img.png)**
> *Resultado Esperado (Ótimo): Custo 247,00 em 15,42 ms.*

### 2. Resultados do Algoritmo Genético (10 Cidades)

**Tabela Resumo:**

| Mutação | Melhor Custo | Pior Custo | Tempo Médio (ms) |
| :--- |:-------------|:-----------|:-----------------|
| **Troca** | 247,00 | 250,00 | 30.20 |
| **Inserção** | 247,00 | 249,00 | 31.50 |
| **Inversão** | 247,00 | 250,00 | 31.48 |
| **Mistura** | 247,00 | 250,00 | 31.70 |

**Evidências Visuais (Melhor vs Pior Execução):**

#### A. Mutação Troca (Swap)
> **Melhor Resultado**
> ![img_2.png](relatorio/img_2.png)
>
> **Pior Resultado**
> ![img_1.png](relatorio/img_1.png)

#### B. Mutação Inserção (Insertion)
> **Melhor Resultado**
> ![img_4.png](relatorio/img_4.png)
>
> **Pior Resultado**
> ![img_3.png](relatorio/img_3.png)

#### C. Mutação Inversão (Inversion)
> **Melhor Resultado**
> ![img_5.png](relatorio/img_5.png)
>
> **Pior Resultado**
> ![img_6.png](relatorio/img_6.png)

#### D. Mutação Mistura (Scramble)
> **Melhor Resultado**
> ![img_8.png](relatorio/img_8.png)
>
> **Pior Resultado**
> ![img_7.png](relatorio/img_7.png)

---

## 📍 Cenário 2: 15 Cidades (Média Complexidade)

A complexidade aumenta fatorialmente ($1.3 \times 10^{12}$ combinações). A Força Bruta começa a apresentar tempos perceptíveis.

### 1. Referência (Força Bruta)
*Execução realizada com sucesso:*
> **![img_9.png](relatorio/img_9.png)**
> *Resultado Esperado (Ótimo): Custo 217,00 em 598,33 ms.*

### 2. Resultados do Algoritmo Genético (15 Cidades)

**Tabela Resumo:**

| Mutação | Melhor Custo | Pior Custo | Tempo Médio (ms) |
| :--- |:-------------|:-----------|:-----------------|
| **Troca** | 221,00 | 288,00 | 31.12 |
| **Inserção** | 220,00 | 288,00 | 32.45 |
| **Inversão** | 217,00 | 240,00 | 32.81 |
| **Mistura** | 217,00 | 265,00 | 33.22 |

**Evidências Visuais:**

#### A. Mutação Troca
> **Melhor Resultado:** ![img_11.png](relatorio/img_11.png) | **Pior Resultado:** ![img_10.png](relatorio/img_10.png)

#### B. Mutação Inserção
> **Melhor Resultado:** ![img_13.png](relatorio/img_13.png) | **Pior Resultado:** ![img_12.png](relatorio/img_12.png)

#### C. Mutação Inversão
> **Melhor Resultado:** ![img_14.png](relatorio/img_14.png) | **Pior Resultado:** ![img_15.png](relatorio/img_15.png)

#### D. Mutação Mistura
> **Melhor Resultado:** ![img_16.png](relatorio/img_16.png) | **Pior Resultado:** ![img_17.png](relatorio/img_17.png)

---

## 📍 Cenário 3: 20 Cidades (Alta Complexidade)

Neste cenário ($19! \approx 10^{17}$ combinações), a eficiência da implementação **Branch & Bound** é posta à prova. O tempo da força bruta salta drasticamente (de milissegundos para minutos).

### 1. Solução de Referência (Força Bruta Otimizada)
> **![img_18.png](relatorio/img_18.png)**
>
> *Custo Encontrado: 296,00 | Tempo Total: 477949.45 ms (Aprox. 8 minutos)*

### 2. Resultados do Algoritmo Genético (20 Cidades)

**Tabela Resumo:**

| Mutação | Melhor Custo | Pior Custo | Tempo Médio (ms) |
| :--- |:-------------|:-----------|:-----------------|
| **Troca** | 331,00 | 412,00 | 42.51 |
| **Inserção** | 331,00 | 397,00 | 41.70 |
| **Inversão** | 308,00 | 366,00 | 42.33 |
| **Mistura** | 311,00 | 395,00 | 40.25 |

**Evidências Visuais (Melhor vs Pior):**

#### A. Mutação Troca (Swap)
> **Melhor Resultado**
> ![img_19.png](relatorio/img_19.png)
>
> **Pior Resultado**
> ![img_20.png](relatorio/img_20.png)

#### B. Mutação Inserção (Insertion)
> **Melhor Resultado**
> ![img_22.png](relatorio/img_22.png)
>
> **Pior Resultado**
> ![img_21.png](relatorio/img_21.png)

#### C. Mutação Inversão (Inversion)
> **Melhor Resultado**
> ![img_23.png](relatorio/img_23.png)
>
> **Pior Resultado**
> ![img_24.png](relatorio/img_24.png)

#### D. Mutação Mistura (Scramble)
> **Melhor Resultado**
> ![img_25.png](relatorio/img_25.png)
>
> **Pior Resultado**
> ![img_26.png](relatorio/img_26.png)

---

## 📝 Conclusão Final

1.  **Desempenho da Força Bruta:** A implementação com Branch & Bound mostrou-se eficiente até 15 cidades (~0,6 segundos). Porém, ao passar para 20 cidades, o tempo subiu exponencialmente para quase 8 minutos, confirmando a inviabilidade da abordagem exata para instâncias maiores.
2.  **Melhor Operador de Mutação:** Nos testes realizados, a mutação de **Inversão** apresentou o melhor desempenho. Ela foi a única (junto com mistura) a encontrar o custo ótimo em 15 cidades e obteve o menor custo (308) no cenário de 20 cidades, ficando muito próxima do ótimo global (296).
3.  **Estabilidade:** A mutação de **Inversão** também foi a mais estável, apresentando a menor variação entre o melhor e o pior caso nas execuções de alta complexidade.
4.  **Tempo de Execução:** O Algoritmo Genético manteve o tempo de execução extremamente baixo (média abaixo de **45 ms**) mesmo para 20 cidades, provando sua eficiência como heurística para obter soluções de alta qualidade em tempo real.