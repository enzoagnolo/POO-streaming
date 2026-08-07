package br.com.streaming.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {

    // Aula 3
    public static final String NOME_PLATAFORMA = "JavaFlix";
    public static int contadorUsuarios = 0;

    private String email;
    private String nome;
    private boolean ativo;

    // Associação 1..*
    private List<Video> historicoAssistidos;

    public Usuario() {
        this.ativo = true;
        this.historicoAssistidos = new ArrayList<>();
        contadorUsuarios++;
    }

    public Usuario(String email, String nome) {
        this.email = email;
        this.nome = nome;
        this.ativo = true;
        this.historicoAssistidos = new ArrayList<>();
        contadorUsuarios++;
    }

    public void assistirVideo(Video v) {
        historicoAssistidos.add(v);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public List<Video> getHistoricoAssistidos() {
        return historicoAssistidos;
    }

    public void setHistoricoAssistidos(List<Video> historicoAssistidos) {
        this.historicoAssistidos = historicoAssistidos;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "email='" + email + '\'' +
                ", nome='" + nome + '\'' +
                ", ativo=" + ativo +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(email, usuario.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}