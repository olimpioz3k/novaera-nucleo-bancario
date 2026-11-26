package br.com.novabanco.negocio;

import br.com.novabanco.ContaBancaria;
import br.com.novabanco.OperacaoInvalidaException;
import br.com.novabanco.armazenamento.RepositorioContas;

public class ServicoTransferencia {

    private final RepositorioContas repositorio;
    private final RegraTarifa regraTarifa;

    public ServicoTransferencia(RepositorioContas repositorio, RegraTarifa regraTarifa) {
        if (repositorio == null || regraTarifa == null) {
            throw new OperacaoInvalidaException("Repositorio e regra de tarifa sao obrigatorios.");
        }
        this.repositorio = repositorio;
        this.regraTarifa = regraTarifa;
    }

    public double transferir(String codigoOrigem, String codigoDestino, double valor) {
        if (valor <= 0) {
            throw new OperacaoInvalidaException("Valor da transferencia deve ser positivo.");
        }
        if (codigoOrigem == null || codigoDestino == null || codigoOrigem.equals(codigoDestino)) {
            throw new OperacaoInvalidaException("Contas de origem e destino devem ser validas e distintas.");
        }

        ContaBancaria origem = repositorio.buscarPorCodigo(codigoOrigem)
                .orElseThrow(() -> new OperacaoInvalidaException("Conta de origem inexistente: " + codigoOrigem));
        ContaBancaria destino = repositorio.buscarPorCodigo(codigoDestino)
                .orElseThrow(() -> new OperacaoInvalidaException("Conta de destino inexistente: " + codigoDestino));

        double tarifa = regraTarifa.calcular(valor);
        origem.debitar(valor + tarifa);
        destino.creditar(valor);
        return tarifa;
    }
}
