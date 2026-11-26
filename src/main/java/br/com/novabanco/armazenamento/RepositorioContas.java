package br.com.novabanco.armazenamento;

import br.com.novabanco.ContaBancaria;
import java.util.List;
import java.util.Optional;

public interface RepositorioContas {

    void salvar(ContaBancaria conta);

    Optional<ContaBancaria> buscarPorCodigo(String codigoConta);

    List<ContaBancaria> buscarTodas();
}
