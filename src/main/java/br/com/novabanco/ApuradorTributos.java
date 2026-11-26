package br.com.novabanco;

import java.util.Collection;

public class ApuradorTributos {

    private double totalApurado;

    public void registrar(ItemTributavel item) {
        if (item == null) {
            throw new OperacaoInvalidaException("Item tributavel nao pode ser nulo.");
        }
        totalApurado += item.calcularTributo();
    }

    public void registrarTodos(Collection<? extends ItemTributavel> itens) {
        if (itens == null) return;
        itens.forEach(this::registrar);
    }

    public double getTotalApurado() {
        return totalApurado;
    }

    public void zerar() {
        totalApurado = 0.0;
    }
}
