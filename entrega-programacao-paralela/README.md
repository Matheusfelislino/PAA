# Programacao Paralela

Projeto de comparacao entre Merge Sort sequencial e Merge Sort paralelo para vetores de `byte`.

## Estrutura

- `src/MergeSort.java`: algoritmo base sequencial e merge de dois vetores ordenados.
- `src/MainSequencial.java`: execucao sem paralelismo, com menu, logs e medicao de tempo.
- `src/ThreadOrdenadora.java`: thread que ordena uma parte do vetor.
- `src/ThreadJuntadora.java`: thread que junta dois vetores ordenados.
- `src/OrdenadorParalelo.java`: divide o vetor, dispara threads e junta os resultados.
- `src/MainParalelo.java`: execucao paralela, com menu, logs e medicao de tempo.
- `src/Util.java`: leitura, geracao e impressao de vetores.
- `src/MaiorVetorAproximado.java`: estimativa de maior vetor suportado com memoria limitada.
- `src/TestesOrdenacao.java`: comparacao automatica entre ordenacao sequencial e paralela.
- `docs/diario.md`: registro das atividades com data e hora.
- `docs/relato.md`: resumo dos testes e conclusao.
- `Servidor/`: programa servidor e thread aceitadora de conexões.
- `Cliente/`: programa cliente e auxiliares de entrada e divisão do vetor.
- `Compartilhado/`: classes de mensagens usadas pelos dois programas.

## Compilar com Java 11 ou superior

Execute na pasta `entrega-programacao-paralela`. Compile cliente e servidor em
diretórios separados, pois cada lado tem sua própria classe `Util`.

```sh
javac -encoding UTF-8 -d build/servidor src/*.java Servidor/*.java Compartilhado/*.java
javac -encoding UTF-8 -d build/cliente Cliente/*.java Compartilhado/*.java src/Parceiro.java
```

## Executar a ordenação distribuída

Em terminais separados, inicie dois servidores. Para testar na mesma máquina,
use portas diferentes.

```sh
java -cp build/servidor Servidor 3000
java -cp build/servidor Servidor 3001
```

Em outro terminal, execute o cliente.

```sh
java -cp build/cliente Cliente localhost:3000 localhost:3001
```

Para rodar em máquinas distintas, substitua `localhost` pelo IP ou nome de
cada máquina e use a porta onde seu servidor está escutando. Sem argumento,
o servidor usa a porta 3000.

O cliente pergunta o tamanho e como preencher o vetor antes de abrir as
conexões. Por padrão, o peso de cada servidor é a quantidade de processadores
que sua JVM informa. Se houver uma medida melhor da capacidade relativa das
máquinas, passe pesos inteiros positivos em `host:porta:peso`. Por exemplo,
`localhost:3000:1 localhost:3001:3` atribui aproximadamente um quarto do
vetor ao primeiro servidor e três quartos ao segundo.

Cada servidor ordena sua fatia com as threads da Atividade 1. O cliente
solicita merges de pares de fatias em rodadas, até obter o vetor completo.
Cada servidor atende a uma conexão por vez e passa à próxima quando a
supervisora termina. Ao concluir, o cliente avisa aos servidores que está
encerrando a sessão e oferece a impressão do vetor final.

Digite `DESATIVAR` no terminal de cada servidor para fechar a porta e encerrar
a sessão ativa, se houver.

## Executar a Atividade 1 localmente

```sh
java -cp build/servidor MainSequencial
java -cp build/servidor MainParalelo
java -cp build/servidor TestesOrdenacao 1000 10000 100000
java -Xmx8G -cp build/servidor MaiorVetorAproximado
```

## Contratos usados na integracao

```java
public static byte[] sort(byte[] v)
public static byte[] merge(byte[] a, byte[] b)
public static byte[] ordenar(byte[] v)
public static byte[] gerarAleatorio(int n)
public static byte[] lerManual(int n)
public static void imprimir(byte[] v, int ini, int fim)
```

## Observacoes

As threads usam `start()` e `join()` para garantir que os resultados sejam recuperados somente apos a finalizacao. Os logs no console indicam as etapas da ordenacao e ajudam na demonstracao do funcionamento.
