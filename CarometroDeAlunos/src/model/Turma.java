package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Turma {

    private long id;
    private String nome;
    private Curso curso;
    private Escola escola;
    private String periodo; //ano e semestre
    private String status; //ativo ou inativo
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Turma() {
    }

    //construtor para pegar objeto do banco
    public Turma(long id, String nome, Curso curso, Escola escola, String periodo, String status, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
        this.escola = escola;
        this.periodo = periodo;
        this.status = status;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Turma(String nome, Curso curso, Escola escola, String periodo, String status, LocalDateTime dtCriacao) {
        this.nome = nome;
        this.curso = curso;
        this.escola = escola;
        this.periodo = periodo;
        this.status = status;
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

    public Curso getCurso() {
        return curso;
    }

    public Escola getEscola() {
        return escola;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
        return "Id: " + id + "\nNome: " + nome + " - " + escola.getNome() + " - " + periodo + "\nStatus: " + status + "\n";
    }

    public String toStringMatricula() {
        return nome + " - " + escola.getNome() + " - " + periodo;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 43 * hash + Objects.hashCode(this.nome);
        hash = 43 * hash + Objects.hashCode(this.curso);
        hash = 43 * hash + Objects.hashCode(this.escola);
        hash = 43 * hash + Objects.hashCode(this.periodo);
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
        final Turma other = (Turma) obj;
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        if (!Objects.equals(this.periodo, other.periodo)) {
            return false;
        }
        if (!Objects.equals(this.curso, other.curso)) {
            return false;
        }
        return Objects.equals(this.escola, other.escola);
    }
}
