package model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Matricula {

    private long id;
    private Aluno aluno;
    private Turma turma;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Matricula() {
    }

    //construtor para pegar objeto do banco
    public Matricula(long id, Aluno aluno, Turma turma, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.aluno = aluno;
        this.turma = turma;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Matricula(Aluno aluno, Turma turma, LocalDateTime dtCriacao) {
        this.aluno = aluno;
        this.turma = turma;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtCriacao;
    }

    public long getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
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
        return "Id: " + id + "\nAluno = " + aluno.toStringMatricula() + "\nTurma = " + turma.toStringMatricula() + "\n";
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 89 * hash + Objects.hashCode(this.aluno);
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
        final Matricula other = (Matricula) obj;
        return Objects.equals(this.aluno, other.aluno);
    }
}
