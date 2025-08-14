package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Usuario {
    private long id;
    private Pessoa pessoa;
    private Escola escola;
    private String login;
    private String senha;
    private String tipo;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Usuario() {
    }
    
    //construtor para pegar objeto do banco
    public Usuario(long id, Pessoa pessoa, Escola escola, String login, String senha, String tipo, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.pessoa = pessoa;
        this.escola = escola;
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Usuario(Pessoa pessoa, Escola escola, String login, String senha, String tipo, LocalDateTime dtCriacao) {
        this.pessoa = pessoa;
        this.escola = escola;
        this.login = login;
        this.senha = senha;
        this.tipo = tipo;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtCriacao;
    }

    public long getId() {
        return id;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public Escola getEscola() {
        return escola;
    }

    public void setEscola(Escola escola) {
        this.escola = escola;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public LocalDateTime getDtModificacao() {
        return dtModificacao;
    }

    public void setDtModificacao(LocalDateTime dtModificacao) {
        this.dtModificacao = dtModificacao;
    }

    @Override
    public String toString() {
        if (escola == null) {
            return "\nId: " + id + "\nPessoa: " + pessoa.getNome() + "\nEscola: NAO EXISTE ESCOLA VINCULADO AO USUARIO"
                    + "\nLogin: " + login + "\nTipo: " + tipo;
        } else {
            return "\nId: " + id + "\nPessoa: " + pessoa.getNome() + "\nEscola: " + escola.getNome()
                    + "\nLogin: " + login + "\nTipo: " + tipo;
        }
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + Objects.hashCode(this.pessoa);
        hash = 17 * hash + Objects.hashCode(this.escola);
        hash = 17 * hash + Objects.hashCode(this.login);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Usuario other = (Usuario) obj;
        if (!Objects.equals(this.login, other.login)) {
            return false;
        }
        if (!Objects.equals(this.pessoa, other.pessoa)) {
            return false;
        }
        return Objects.equals(this.escola, other.escola);
    }
}
