package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class RegistroProfessor {

    DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private long id;
    private Usuario professor;
    private Turma turma;
    private String periodo; //1º TRIMESTRE, 1ºBIMESTRE, 1ºSEMESTRE. . .
    private String disciplina;
    private String revisaoGeral;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public RegistroProfessor() {
    }

    //construtor para pegar objeto do banco
    public RegistroProfessor(long id, Usuario professor, Turma turma, String periodo, String disciplina, String revisaoGeral, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.professor = professor;
        this.turma = turma;
        this.periodo = periodo;
        this.disciplina = disciplina;
        this.revisaoGeral = revisaoGeral;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public RegistroProfessor(Usuario professor, Turma turma, String periodo, String disciplina, String revisaoGeral, LocalDateTime dtCriacao) {
        this.professor = professor;
        this.turma = turma;
        this.periodo = periodo;
        this.disciplina = disciplina;
        this.revisaoGeral = revisaoGeral;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtCriacao;
    }

    public long getId() {
        return id;
    }

    public Usuario getProfessor() {
        return professor;
    }

    public Turma getTurma() {
        return turma;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public String getRevisaoGeral() {
        return revisaoGeral;
    }

    public void setRevisaoGeral(String revisaoGeral) {
        this.revisaoGeral = revisaoGeral;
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
        return "Id: " + id + "\nProfessor: " + professor.getPessoa().getNome() + " | Data: " + dtCriacao.format(df) + "\nTurma: " + turma.toStringMatricula() + "\nDisciplina: " + disciplina + " | Periodo: " + periodo + "\nRevisao Geral da Turma: " + revisaoGeral + "\n";
    }

    public String toStringDescricao() {
        return professor.getPessoa().getNome() + " | Data: " + dtCriacao.format(df) + "\nRevisao Geral da Turma: " + revisaoGeral + "\n";
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 61 * hash + Objects.hashCode(this.professor);
        hash = 61 * hash + Objects.hashCode(this.turma);
        hash = 61 * hash + Objects.hashCode(this.periodo);
        hash = 61 * hash + Objects.hashCode(this.disciplina);
        hash = 61 * hash + Objects.hashCode(this.revisaoGeral);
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
        final RegistroProfessor other = (RegistroProfessor) obj;
        if (!Objects.equals(this.periodo, other.periodo)) {
            return false;
        }
        if (!Objects.equals(this.disciplina, other.disciplina)) {
            return false;
        }
        if (!Objects.equals(this.revisaoGeral, other.revisaoGeral)) {
            return false;
        }
        if (!Objects.equals(this.professor, other.professor)) {
            return false;
        }
        return Objects.equals(this.turma, other.turma);
    }
}
