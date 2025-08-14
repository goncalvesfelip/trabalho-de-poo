package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class RegistroProfessorDescricao {

    DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private long id;
    private RegistroProfessor registro;
    private Aluno aluno;
    private String observacao;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public RegistroProfessorDescricao() {
    }

    //construtor para pegar objeto do banco
    public RegistroProfessorDescricao(long id, RegistroProfessor registro, Aluno aluno, String observacao, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.registro = registro;
        this.aluno = aluno;
        this.observacao = observacao;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public RegistroProfessorDescricao(RegistroProfessor registro, Aluno aluno, String observacao, LocalDateTime dtCriacao) {
        this.registro = registro;
        this.aluno = aluno;
        this.observacao = observacao;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtCriacao;
    }

    public long getId() {
        return id;
    }

    public RegistroProfessor getRegistro() {
        return registro;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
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
        return "Id: " + id + "\nRegistro: " + registro.toStringDescricao() + "\nAluno: " + aluno.toStringMatricula() + "\nData: " + dtCriacao.format(df) + "\nObservacao: " + observacao + "\n\n";
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 37 * hash + Objects.hashCode(this.registro);
        hash = 37 * hash + Objects.hashCode(this.aluno);
        hash = 37 * hash + Objects.hashCode(this.observacao);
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
        final RegistroProfessorDescricao other = (RegistroProfessorDescricao) obj;
        if (!Objects.equals(this.observacao, other.observacao)) {
            return false;
        }
        if (!Objects.equals(this.registro, other.registro)) {
            return false;
        }
        return Objects.equals(this.aluno, other.aluno);
    }
}
