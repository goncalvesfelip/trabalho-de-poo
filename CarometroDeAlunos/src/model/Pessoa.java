package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pessoa {

    private long id;
    private String nome;
    private LocalDate nascimento;
    private String telefone;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Pessoa() {
    }

    //construtor para pegar objeto do banco
    public Pessoa(long id, String nome, LocalDate nascimento, String telefone, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.nome = nome;
        this.nascimento = nascimento;
        this.telefone = telefone;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Pessoa(String nome, LocalDate nascimento, String telefone, LocalDateTime dtCriacao) {
        this.nome = nome;
        this.nascimento = nascimento;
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

    public LocalDate getNascimento() {
        return nascimento;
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
        return "Id: " + id + "\nNome: " + nome + "\nTelefone: " + telefone + "\n";
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + (int) (this.id ^ (this.id >>> 32));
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
        final Pessoa other = (Pessoa) obj;
        return this.id == other.id;
    }
}
