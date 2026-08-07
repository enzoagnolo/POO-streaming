package br.com.streaming.financeiro;

import br.com.streaming.model.Usuario;

public class Assinatura {

    private String dataInicio;
    private double valor;

    private CartaoDeCredito cartaoDeCredito;
    private Usuario usuario;

    public Assinatura() {
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public CartaoDeCredito getCartaoDeCredito() {
        return cartaoDeCredito;
    }

    public void setCartaoDeCredito(CartaoDeCredito cartaoDeCredito) {
        this.cartaoDeCredito = cartaoDeCredito;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "Assinatura{" +
                "dataInicio='" + dataInicio + '\'' +
                ", valor=" + valor +
                '}';
    }
}