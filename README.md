# Sistema de Cadastro de Clientes e Contatos

Projeto Integrador em Java Console com CRUD de clientes e contatos, usando apenas matrizes (`String[][]`). Cada cliente pode ter vários contatos (relação 1 para muitos).

## Funcionalidades
- **Clientes:** incluir, listar, consultar, alterar, apagar e ordenar por nome
- **Contatos:** incluir, listar todos, listar por cliente, alterar e apagar
- **Relatórios:** contatos por cliente e sumarização (totais, média e clientes sem contato)
- Ao apagar um cliente, seus contatos também são removidos

## Regras do projeto
- Sem variáveis globais, coleções (`ArrayList`, `Map`...), arquivos, banco de dados ou classes de entidade
- Matrizes crescem dinamicamente e a ordenação por nome é feita manualmente

## Como executar
```bash
javac -encoding UTF-8 Main.java
java Main
```

## Observações
- O programa já começa com 20 clientes e 30 contatos, copiados dos CSVs para dentro do código
- Os dados não são salvos ao fechar o programa
