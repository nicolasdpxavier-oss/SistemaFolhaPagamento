# Sistema de Folha de Pagamento

Neste projeto, desenvolvi um programa de console em Java para cadastrar colaboradores e calcular o total da folha de pagamento.

## Tipos de colaboradores

- **Padrão:** recebe o salário-base fixo de R$ 2.000,00.
- **Comissionado:** recebe o salário-base mais a comissão calculada sobre as vendas.
- **Produção:** recebe o salário-base mais o valor calculado pelas peças produzidas.

## Funcionalidades

- Cadastro de colaboradores em uma lista ArrayList.
- Validação de matrícula positiva e sem repetição.
- Validação de nome e de valores numéricos não negativos.
- Listagem dos colaboradores cadastrados.
- Cálculo do salário final de cada tipo e do total da folha.

## Estrutura

- src/Colaborador.java: classe-base com os dados comuns.
- src/ColaboradorPadrao.java: colaborador que recebe apenas o salário-base.
- src/ColaboradorComissionado.java: calcula comissão sobre as vendas.
- src/ColaboradorProducao.java: calcula o valor da produção.
- src/Principal.java: menu interativo do programa.

## Como executar no IntelliJ IDEA

1. Selecione File > Open e abra a pasta SistemaFolhaPagamento.
2. Configure um JDK 17 ou superior.
3. Abra src/Principal.java e execute o método main.