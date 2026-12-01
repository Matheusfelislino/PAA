# Diário de Desenvolvimento

Equipe: Guilherme, Jodu e Matheus.

## 26/11/2026 — Em aula

Lemos o enunciado da Atividade 2 e revisamos os exemplos do professor sobre
comunicação entre cliente e servidor e distribuição de tarefas entre
trabalhadores. Definimos o formato `host:porta[:peso]` para informar os
servidores ao cliente e planejamos as mensagens para pedir uma ordenação,
solicitar um merge e buscar o resultado.

- **Matheus:** iniciou a estrutura do servidor com as classes `Servidor` e
  `AceitadoraDeConexao`. A aceitadora inicia a supervisora e espera seu término
  com `join()`, permitindo atender um cliente por vez.
- **Guilherme:** preparou a entrada do cliente com `Teclado` e `Util`, incluindo
  a escolha entre digitar os elementos e gerar o vetor aleatoriamente. Também
  criou os auxiliares para interpretar os endereços e dividir o vetor por pesos.

## 30/11/2026 — Integração da equipe

Integramos na `staging` a estrutura do servidor e os auxiliares do cliente.
Recuperamos as classes `Parceiro` e `SupervisoraDeConexao` e completamos o
protocolo de mensagens compartilhadas. Mantivemos a ordenação paralela da
Atividade 1 para processar as fatias recebidas pelo servidor.

Concluímos o cliente, que pergunta como montar o vetor antes de abrir as
conexões. Usamos a quantidade de processadores informada por cada servidor
como peso padrão e mantivemos a opção de informar um peso manual. O cliente
envia as fatias, busca os resultados e solicita merges em rodadas até obter
o vetor completo. Ao terminar, envia um pedido de saída a cada servidor.

Ajustamos o comando `DESATIVAR` para fechar a porta de escuta e a conexão ativa,
quando houver. Atualizamos o README com os comandos de compilação e execução.

## 30/11/2026 — Testes locais

Compilamos o cliente e o servidor com Java 11. Nos testes da Atividade 1,
as versões sequencial e paralela retornaram resultados iguais para vetores
de 1.000, 10.000, 100.000 e 1.000.000 de elementos.

Executamos o cliente com até três servidores em portas diferentes no mesmo
notebook. Verificamos o preenchimento manual e aleatório, a divisão com pesos
automáticos e manuais, os merges remotos e a ordenação quando algum servidor
recebe uma fatia vazia. Em um teste com 12 elementos, os servidores de pesos
2 e 4 receberam 4 e 8 elementos, respectivamente, e o resultado final
coincidiu com o vetor ordenado esperado.

Confirmamos que o segundo cliente aguardou a saída do primeiro e que
`DESATIVAR` funcionou com o servidor ocioso e com uma conexão aberta.
Ficou pendente repetir o teste com os servidores em notebooks distintos
na mesma rede.
