# Diario de Bordo - Nucleo Bancario (NovaEra Bank)

Autor: Joao Olimpio  
Projeto: `br.com.novabanco:nucleo-bancario` (Java 21, Maven, JUnit 5, Git)

---

## Problema 1: Pacote declarado divergente da arvore de diretorios no Maven

**O que aconteceu:**  
Ao criar as classes da camada de armazenamento (`RepositorioContas` e `RepositorioContasMemoria`), os arquivos foram inicialmente salvos na raiz do pacote `br/com/novabanco/` enquanto declaravam `package br.com.novabanco.armazenamento;`. Ao compilar com `mvn test`, o compilador acusou erro de resolucao de simbolo ao importar `br.com.novabanco.armazenamento.RepositorioContas` em `ServicoTransferencia`.

**Como foi resolvido:**  
Os arquivos foram movidos para o diretorio correspondente ao pacote (`src/main/java/br/com/novabanco/armazenamento/`), alinhando a hierarquia fisica de pastas ao `package` declarado em cada classe.

**O que eu faria diferente:**  
Antes de escrever novas camadas (repositorio, negocio, testes), criaria primeiro a estrutura de subpastas de pacotes tanto em `src/main/java` quanto em `src/test/java`, mantendo a organizacao consistente desde o inicio.

---

## Problema 2: Comparacao de contas por referencia de memoria em vez de codigo da conta

**O que aconteceu:**  
Ao testar igualdade entre duas instancias de `ContaRendimento` representando a mesma conta (`NE-2003`), `assertEquals(c1, c2)` falhou porque `ContaBancaria` ainda herdava o `equals` padrao de `Object`, que compara enderecos de memoria em vez do identificador de negocio (`codigoConta`).

**Como foi resolvido:**  
Sobrescrevemos `equals(Object)` e `hashCode()` em `ContaBancaria` utilizando `Objects.equals(codigoConta, outra.codigoConta)` e `Objects.hash(codigoConta)`, garantindo consistencia tanto em comparacoes diretas quanto em colecoes baseadas em hash.

**O que eu faria diferente:**  
Sempre definiria a identidade logica (`equals` e `hashCode`) de entidades de dominio logo na criacao da classe base, junto com um `toString()` legivel para facilitar a depuracao.

---

## Problema 3: Exposicao de colecoes internas e risco de `NullPointerException` na busca de contas

**O que aconteceu:**  
Na primeira versao de `InstituicaoFinanceira`, a busca de conta retornava `null` quando o codigo nao existia, o que gerava `NullPointerException` no chamador se nao houvesse checagem manual. Alem disso, retornar a lista interna de movimentacoes diretamente permitia que codigo externo alterasse o historico sem passar pelas regras do banco.

**Como foi resolvido:**  
Alteramos `localizarConta(String)` para retornar `Optional<ContaBancaria>`, forcando o tratamento explicito de contas inexistentes, e protegemos os metodos de leitura (`listarContas()` e `listarHistoricoCompleto()`) com `List.copyOf(...)` e `Collections.unmodifiableList(...)`.

**O que eu faria diferente:**  
Adotaria `Optional` para buscas que podem nao encontrar resultado e retornos imutaveis para colecoes internas como padrao obrigatorio de encapsulamento desde o primeiro rascunho da classe.
