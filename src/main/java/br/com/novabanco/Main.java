package br.com.novabanco;

import br.com.novabanco.armazenamento.RepositorioContas;
import br.com.novabanco.armazenamento.RepositorioContasMemoria;
import br.com.novabanco.negocio.ServicoTransferencia;
import br.com.novabanco.negocio.TarifaProgressiva;

public class Main {

    public static void main(String[] args) {
        InstituicaoFinanceira banco = new InstituicaoFinanceira("NovaEra Bank");
        RepositorioContas repositorio = new RepositorioContasMemoria();

        Titular mariana = new Titular("Mariana Costa", "41287654321");
        Titular pedro = new Titular("Pedro Henrique", "98712345600");
        Titular camila = new Titular("Camila Ferreira", "55522233399");

        ContaCorrentePadrao ccMariana = new ContaCorrentePadrao("NE-1001", mariana, 2400.00, 800.00);
        ContaRendimento crPedro = new ContaRendimento("NE-2001", pedro, 4500.00, 0.008);
        ContaCorrentePadrao ccCamila = new ContaCorrentePadrao("NE-1002", camila, 950.00, 300.00);

        banco.cadastrarConta(ccMariana);
        banco.cadastrarConta(crPedro);
        banco.cadastrarConta(ccCamila);

        repositorio.salvar(ccMariana);
        repositorio.salvar(crPedro);
        repositorio.salvar(ccCamila);

        banco.registrarDeposito("NE-1001", 600.00);
        banco.registrarSaque("NE-1002", 250.00);

        ServicoTransferencia servico = new ServicoTransferencia(repositorio, new TarifaProgressiva());
        double tarifaAplicada = servico.transferir("NE-1001", "NE-2001", 1200.00);

        banco.executarFechamentoGeral();

        ApoliceSeguro seguroMariana = new ApoliceSeguro("AP-7701", mariana, 80000.00);
        ApuradorTributos apurador = new ApuradorTributos();
        apurador.registrar(ccMariana);
        apurador.registrar(ccCamila);
        apurador.registrar(seguroMariana);

        System.out.println("====================================================");
        System.out.println("  " + banco.getNomeInstituicao() + " - Demonstracao do Nucleo");
        System.out.println("====================================================");
        banco.listarContas().forEach(System.out::println);
        System.out.printf("Tarifa da transferencia (R$ 1200.00): R$ %.2f%n", tarifaAplicada);
        System.out.printf("Patrimonio sob custodia: R$ %.2f%n", banco.somarPatrimonioSobCustodia());
        System.out.printf("Total de tributos apurados: R$ %.2f%n", apurador.getTotalApurado());
        System.out.println("Contas com saldo >= R$ 1500.00: " + banco.filtrarPorSaldoMinimo(1500.00).size());
        System.out.println("Lancamentos registrados no historico: " + banco.listarHistoricoCompleto().size());
    }
}
