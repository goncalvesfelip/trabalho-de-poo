package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Escola {

    private long id;
    private String nome;
    private String cidade;
    private String telefone;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Escola() {
    }

    //construtor para pegar objeto do banco
    public Escola(long id, String nome, String cidade, String telefone, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.telefone = telefone;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Escola(String nome, String cidade, String telefone, LocalDateTime dtCriacao) {
        this.nome = nome;
        this.cidade = cidade;
        this.telefone = telefone;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtCriacao;
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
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
        return "\nId: " + id + "\nNome: " + nome + "\nCidade: " + cidade + "\nTelefone: " + telefone;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.nome);
        hash = 79 * hash + Objects.hashCode(this.cidade);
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
        final Escola other = (Escola) obj;
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        return Objects.equals(this.cidade, other.cidade);
    }
}
