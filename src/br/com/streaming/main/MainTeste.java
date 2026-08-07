package br.com.streaming.main;

import br.com.streaming.financeiro.Pagamento;
import br.com.streaming.financeiro.PagamentoBoleto;
import br.com.streaming.financeiro.PagamentoCartao;
import br.com.streaming.financeiro.PagamentoPix;
import br.com.streaming.financeiro.ProcessadorDePagamento;

public class MainTeste {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE PAGAMENTOS ===\n");

        ProcessadorDePagamento processador = new ProcessadorDePagamento();

        Pagamento cartao = (Pagamento) new PagamentoCartao();
        Pagamento pix = (Pagamento) new PagamentoPix();
        Pagamento boleto = (Pagamento) new PagamentoBoleto();

        processador.finalizarCompra(cartao, 150.50);
        processador.finalizarCompra(pix, 89.90);
        processador.finalizarCompra(boleto, 320.00);
    }
}