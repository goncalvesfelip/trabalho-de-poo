package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Aluno {

    DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private long id;
    private String nome;
    private String cpf;
    private LocalDate nascimento;
    private String telefone;
    private String email;
    private LocalDateTime dtCriacao;
    private LocalDateTime dtModificacao;

    public Aluno() {
    }

    //construtor para pegar objeto do banco
    public Aluno(long id, String nome, String cpf, LocalDate nascimento, String telefone, String email, LocalDateTime dtCriacao, LocalDateTime dtModificacao) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.nascimento = nascimento;
        this.telefone = telefone;
        this.email = email;
        this.dtCriacao = dtCriacao;
        this.dtModificacao = dtModificacao;
    }

    //construtor para criar objeto e mandar para o banco
    public Aluno(String nome, String cpf, LocalDate nascimento, String telefone, String email, LocalDateTime dtCriacao) {
        this.nome = nome;
        this.cpf = cpf;
        this.nascimento = nascimento;
        this.telefone = telefone;
        this.email = email;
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

    public String getCpf() {
        return cpf;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
        return "Id: " + id + "\nNome: " + nome + "\nTelefone: " + telefone + "\nEmail: " + email + "\n";
    }

    public String toStringMatricula() {
        return "Nome: " + nome + ", Telefone: " + telefone + "Email: " + email;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.cpf);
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
        final Aluno other = (Aluno) obj;
        return Objects.equals(this.cpf, other.cpf);
    }
}
