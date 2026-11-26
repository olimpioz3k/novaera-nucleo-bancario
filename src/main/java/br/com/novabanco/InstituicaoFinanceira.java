package br.com.novabanco;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InstituicaoFinanceira {

    private final String nomeInstituicao;
    private final Map<String, ContaBancaria> contas = new LinkedHashMap<>();
    private final List<Movimentacao> historico = new ArrayList<>();

    public InstituicaoFinanceira(String nomeInstituicao) {
        if (nomeInstituicao == null || nomeInstituicao.isBlank()) {
            throw new OperacaoInvalidaException("Nome da instituicao e obrigatorio.");
        }
        this.nomeInstituicao = nomeInstituicao.trim();
    }

    public void cadastrarConta(ContaBancaria conta) {
        if (conta == null) {
            throw new OperacaoInvalidaException("Conta nao pode ser nula.");
        }
        if (contas.containsKey(conta.getCodigoConta())) {
            throw new OperacaoInvalidaException("Ja existe uma conta com o codigo " + conta.getCodigoConta());
        }
        contas.put(conta.getCodigoConta(), conta);
    }

    public Optional<ContaBancaria> localizarConta(String codigoConta) {
        return Optional.ofNullable(contas.get(codigoConta));
    }

    public void registrarDeposito(String codigoConta, double valor) {
        ContaBancaria conta = obterContaOuFalhar(codigoConta);
        conta.creditar(valor);
        historico.add(Movimentacao.agora(codigoConta, CategoriaMovimento.DEPOSITO, valor, "Deposito em conta"));
    }

    public void registrarSaque(String codigoConta, double valor) {
        ContaBancaria conta = obterContaOuFalhar(codigoConta);
        conta.debitar(valor);
        historico.add(Movimentacao.agora(codigoConta, CategoriaMovimento.SAQUE, valor, "Saque em conta"));
    }

    public void executarFechamentoGeral() {
        contas.values().forEach(conta -> {
            double saldoAntes = conta.getSaldoAtual();
            conta.processarCicloMensal();
            double diferenca = conta.getSaldoAtual() - saldoAntes;
            if (diferenca < 0) {
                historico.add(Movimentacao.agora(
                        conta.getCodigoConta(), CategoriaMovimento.TARIFA_OPERACIONAL, Math.abs(diferenca), "Tarifa mensal"));
            } else if (diferenca > 0) {
                historico.add(Movimentacao.agora(
                        conta.getCodigoConta(), CategoriaMovimento.RENDIMENTO_MENSAL, diferenca, "Rendimento mensal"));
            }
        });
    }

    public double somarPatrimonioSobCustodia() {
        return contas.values().stream()
                .mapToDouble(ContaBancaria::getSaldoAtual)
                .sum();
    }

    public List<ContaBancaria> filtrarPorSaldoMinimo(double saldoMinimo) {
        return contas.values().stream()
                .filter(c -> c.getSaldoAtual() >= saldoMinimo)
                .sorted(Comparator.comparingDouble(ContaBancaria::getSaldoAtual).reversed())
                .toList();
    }

    public List<Movimentacao> extratoDaConta(String codigoConta) {
        return historico.stream()
                .filter(m -> m.codigoConta().equals(codigoConta))
                .toList();
    }

    public List<ContaBancaria> listarContas() {
        return List.copyOf(contas.values());
    }

    public List<Movimentacao> listarHistoricoCompleto() {
        return Collections.unmodifiableList(historico);
    }

    public String getNomeInstituicao() {
        return nomeInstituicao;
    }

    private ContaBancaria obterContaOuFalhar(String codigoConta) {
        return localizarConta(codigoConta)
                .orElseThrow(() -> new OperacaoInvalidaException("Conta nao encontrada: " + codigoConta));
    }
}
