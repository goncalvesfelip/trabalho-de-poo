package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Curso {

    private long id;
    private String nome;
    private String sigla;
    private String tipo;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Curso() {
    }

    //construtor para pegar objeto do banco
    public Curso(long id, String nome, String sigla, String tipo, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.nome = nome;
        this.sigla = sigla;
        this.tipo = tipo;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Curso(String nome, String sigla, String tipo, LocalDateTime dtCriacao) {
        this.nome = nome;
        this.sigla = sigla;
        this.tipo = tipo;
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

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public LocalDateTime getDtModificacao() {
        return dtModificacao;
    }

    public void setDtModificacao(LocalDateTime dataModificacao) {
        this.dtModificacao = dataModificacao;
    }

    @Override
    public String toString() {
        return "Id: " + id + "\nNome: " + sigla + " - " + nome + "\nTipo: " + tipo + "\n";
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 97 * hash + Objects.hashCode(this.nome);
        hash = 97 * hash + Objects.hashCode(this.sigla);
        hash = 97 * hash + Objects.hashCode(this.tipo);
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
        final Curso other = (Curso) obj;
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        if (!Objects.equals(this.sigla, other.sigla)) {
            return false;
        }
        return Objects.equals(this.tipo, other.tipo);
    }
}
