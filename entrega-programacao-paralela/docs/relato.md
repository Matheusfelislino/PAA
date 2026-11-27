# Relato

O projeto distribui a ordenacao de um vetor de `byte` entre varios
servidores. O cliente cria o vetor, divide em partes proporcionais ao
poder computacional de cada servidor, envia cada parte a um servidor
(uma thread do cliente por servidor) e junta as partes ordenadas.
Cada servidor ordena sua parte em paralelo, com as threads da
Atividade 1.

## Ambiente dos testes

(preencher com os dados reais)

| Maquina | Papel | Sistema | Processadores | Memoria | Porta |
| --- | --- | --- | --- | --- | --- |
| | Cliente | | | | - |
| | Servidor 1 | | | | |
| | Servidor 2 | | | | |

## Resultados

(preencher SOMENTE com valores medidos nos testes reais)

| Tamanho | Servidores | Pesos | Tempo | Vetor final ordenado? | Igual ao MergeSort sequencial? |
| --- | --- | --- | --- | --- | --- |
| | 1 | | | | |
| | 2 | | | | |
| | 3 | | | | |

## Casos de borda testados

- [ ] vetor com 1 elemento
- [ ] menos elementos do que servidores
- [ ] vetor digitado a mao
- [ ] segundo cliente conectando depois que o primeiro terminou
- [ ] comando `DESATIVAR` com servidor ocioso
- [ ] servidor fora do ar na hora de conectar

## Conclusao

(preencher a partir dos resultados: ganhou ou perdeu em relacao a um unico servidor,
em quais tamanhos, e por que - custo de rede e serializacao versus ganho de paralelismo)
