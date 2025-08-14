package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    public boolean adicionarAluno(Aluno aluno) {
        String sql = "insert into Aluno (nome, cpf, nascimento, telefone, email, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getCpf());
            stmt.setDate(3, java.sql.Date.valueOf(aluno.getNascimento()));
            stmt.setString(4, aluno.getTelefone());
            stmt.setString(5, aluno.getEmail());
            stmt.setTimestamp(6, java.sql.Timestamp.valueOf(aluno.getDtCriacao()));
            stmt.setTimestamp(7, java.sql.Timestamp.valueOf(aluno.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Aluno> listarAlunos(Escola escolaUser) {
        String sql = "select a.id, a.nome, a.cpf, a.nascimento, a.telefone, a.email, a.dtCriacao, a.dtModificacao from Aluno a \n"
                + "left join Matricula m on a.id = m.idAluno \n"
                + "left join Turma t on t.id = m.idTurma "
                + "where t.idEscola = ? or t.idEscola is null";

        List<Aluno> alunos = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");

                    Date dt = rs.getDate("nascimento");
                    LocalDate nascimento = dt.toLocalDate();

                    String telefone = rs.getString("telefone");
                    String email = rs.getString("email");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    Aluno a = new Aluno(id, nome, cpf, nascimento, telefone, email, dtCriacao, dtModificacao);
                    alunos.add(a);
                }
                return alunos;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public List<Aluno> listarAlunosTurma(Turma turma) {
        String sql = "select a.id, a.nome, a.cpf, a.nascimento, a.telefone, a.email, a.dtCriacao, a.dtModificacao "
                + "from Aluno a left join Matricula m on a.id = m.idAluno where m.idTurma = ?";

        List<Aluno> alunos = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, turma.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");

                    Date dt = rs.getDate("nascimento");
                    LocalDate nascimento = dt.toLocalDate();

                    String telefone = rs.getString("telefone");
                    String email = rs.getString("email");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    Aluno a = new Aluno(id, nome, cpf, nascimento, telefone, email, dtCriacao, dtModificacao);
                    alunos.add(a);
                }
                return alunos;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return alunos;
        }
    }

    public Aluno filtrarAlunos(long idBusca, Escola escolaUser) {
        String sql = "select a.id, a.nome, a.cpf, a.nascimento, a.telefone, a.email, a.dtCriacao, a.dtModificacao from Aluno a\n"
                + "left join Matricula m on a.id = m.idAluno \n"
                + "left join Turma t on t.id = m.idTurma "
                + "where a.id = ? and (t.idEscola = ? or t.idEscola is null)";

        Aluno aluno = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");

                    aluno = buscarAluno(id);
                }
                return aluno;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return aluno;
        }
    }

    public Aluno buscarAlunosTurma(long idBusca, Turma turma) {
        String sql = "select a.id, a.nome, a.cpf, a.nascimento, a.telefone, a.email, a.dtCriacao, a.dtModificacao from Aluno a\n"
                + "left join Matricula m on a.id = m.idAluno \n"
                + "left join Turma t on t.id = m.idTurma "
                + "where a.id = ? and t.id = ?";

        Aluno aluno = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, turma.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");

                    aluno = buscarAluno(id);
                }
            }
            return aluno;
        } catch (SQLException e) {
            System.out.println(e);
            return aluno;
        }
    }

    public Aluno buscarAluno(long idBusca) {
        String sql = "select * from Aluno where id = ? ";
        Aluno aluno = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");

                    Date dt = rs.getDate("nascimento");
                    LocalDate nascimento = dt.toLocalDate();

                    String telefone = rs.getString("telefone");
                    String email = rs.getString("email");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    aluno = new Aluno(id, nome, cpf, nascimento, telefone, email, dtCriacao, dtModificacao);
                }
                return aluno;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return aluno;
        }
    }

    public boolean alterarAluno(Aluno aluno, String coluna) {
        String sql = "update Aluno set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("NOME")) {
                stmt.setString(1, aluno.getNome());
            } else if (coluna.equals("TELEFONE")) {
                stmt.setString(1, aluno.getTelefone());
            } else if (coluna.equals("EMAIL")) {
                stmt.setString(1, aluno.getEmail());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, aluno.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirAluno(Aluno aluno) {
        String sql = "delete from Aluno where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, aluno.getId());

            stmt.execute();

            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("\nNÃO É POSSÍVEL EXCLUIR ESSE ALUNO, EXISTE UMA MATRICULA/VIDA ACADEMICA CADASTRADA COM ELE");
            return false;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }
}
