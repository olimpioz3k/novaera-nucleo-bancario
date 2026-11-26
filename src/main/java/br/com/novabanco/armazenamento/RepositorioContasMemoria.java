package br.com.novabanco.armazenamento;

import br.com.novabanco.ContaBancaria;
import br.com.novabanco.OperacaoInvalidaException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RepositorioContasMemoria implements RepositorioContas {

    private final Map<String, ContaBancaria> armazenamento = new LinkedHashMap<>();

    @Override
    public void salvar(ContaBancaria conta) {
        if (conta == null) {
            throw new OperacaoInvalidaException("Conta invalida para persistencia.");
        }
        armazenamento.put(conta.getCodigoConta(), conta);
    }

    @Override
    public Optional<ContaBancaria> buscarPorCodigo(String codigoConta) {
        return Optional.ofNullable(armazenamento.get(codigoConta));
    }

    @Override
    public List<ContaBancaria> buscarTodas() {
        return List.copyOf(armazenamento.values());
    }
}
