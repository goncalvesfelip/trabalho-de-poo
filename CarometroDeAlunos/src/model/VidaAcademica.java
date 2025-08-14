package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class VidaAcademica {

    DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private long id;
    private String tipo; //(observações, eventos, incidentes, advertências, méritos)
    private Aluno aluno;
    private Turma turma;
    private String descricao;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public VidaAcademica() {
    }

    //construtor para pegar objeto do banco
    public VidaAcademica(long id, String tipo, Aluno aluno, Turma turma, String descricao, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.tipo = tipo;
        this.aluno = aluno;
        this.turma = turma;
        this.descricao = descricao;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public VidaAcademica(String tipo, Aluno aluno, Turma turma, String descricao, LocalDateTime dtCriacao) {
        this.tipo = tipo;
        this.aluno = aluno;
        this.turma = turma;
        this.descricao = descricao;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtCriacao;
    }

    public long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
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
        return "Id: " + id + "\nAluno: " + aluno.getNome() + " | Data: " + dtCriacao.format(df) + "\nTurma: " + turma.toStringMatricula() + "\nTipo: " + tipo + " | Descricao: " + descricao + "\n";
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 19 * hash + Objects.hashCode(this.tipo);
        hash = 19 * hash + Objects.hashCode(this.aluno);
        hash = 19 * hash + Objects.hashCode(this.descricao);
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
        final VidaAcademica other = (VidaAcademica) obj;
        if (!Objects.equals(this.tipo, other.tipo)) {
            return false;
        }
        if (!Objects.equals(this.descricao, other.descricao)) {
            return false;
        }
        return Objects.equals(this.aluno, other.aluno);
    }
}
