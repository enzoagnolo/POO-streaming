package br.com.streaming.financeiro;

public class ProcessadorDePagamento {

    public void finalizarCompra(Pagamento pagamento, double valor) {

        System.out.println("================================");
        System.out.println("Iniciando processamento...");

        pagamento.efetuarPagamento(valor);

        System.out.println("Processamento finalizado com sucesso!");
        System.out.println("================================\n");
    }

}