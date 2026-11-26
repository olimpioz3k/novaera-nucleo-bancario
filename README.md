# NovaEra Bank - Nucleo Bancario em Java 21

Implementacao do motor bancario da **NovaEra Bank**, construida com Java 21, Apache Maven, JUnit 5 e controle de versao Git.

## Visao Geral da Arquitetura

- `br.com.novabanco.Titular`: `record` imutavel com normalizacao e validacao de CPF (11 digitos).
- `br.com.novabanco.ContaBancaria`: classe abstrata com encapsulamento de saldo, validacoes e contrato polimorfico `processarCicloMensal()`.
- `br.com.novabanco.ContaCorrentePadrao`: especializacao com limite de credito, tarifa mensal e implementacao de `ItemTributavel`.
- `br.com.novabanco.ContaRendimento`: especializacao com rendimento mensal configuravel.
- `br.com.novabanco.ApoliceSeguro` e `ApuradorTributos`: calculo desacoplado de tributos via interface `ItemTributavel`.
- `br.com.novabanco.InstituicaoFinanceira`: gestao de contas (`Map`), historico de `Movimentacao` (`enum CategoriaMovimento`) e consultas com `Stream` e `Optional`.
- `br.com.novabanco.armazenamento`: padrao **Repository** (`RepositorioContas` / `RepositorioContasMemoria`).
- `br.com.novabanco.negocio`: padrao **Strategy** para tarifas (`RegraTarifa`, `TarifaFixa`, `TarifaProgressiva`) e **Injecao de Dependencia** em `ServicoTransferencia`.

## Como Executar

```bash
# Rodar testes automatizados
mvn test

# Gerar o pacote executavel (.jar)
mvn clean package

# Executar a demonstracao
java -jar target/nucleo-bancario-1.0.0.jar
```

## Diario de Bordo

Consulte [DIARIO_DE_BORDO.md](DIARIO_DE_BORDO.md) para ver os tres problemas tecnicos enfrentados durante o desenvolvimento, suas solucoes e licoes aprendidas.
