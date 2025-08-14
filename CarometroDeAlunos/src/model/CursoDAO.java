package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    public boolean adicionarCurso(Curso curso) {
        String sql = "insert into Curso (nome, sigla, tipo, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getSigla());
            stmt.setString(3, curso.getTipo());
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(curso.getDtCriacao()));
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(curso.getDtCriacao()));

            stmt.execute();

            return true;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Curso> listarCursos(Escola escolaUser) {
        String sql = "select distinct c.id, c.nome, c.sigla, c.tipo, c.dtCriacao, c.dtModificacao from Curso c \n"
                + "left join Turma t \n"
                + "on c.id = t.idCurso \n"
                + "where t.idEscola = ? or t.idEscola is null";

        List<Curso> cursos = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String sigla = rs.getString("sigla");
                    String tipo = rs.getString("tipo");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    Curso c = new Curso(id, nome, sigla, tipo, dtCriacao, dtModificacao);
                    cursos.add(c);
                }
                return cursos;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public Curso filtrarCursos(long idBusca, Escola escolaUser) {
        String sql = "select distinct c.id from Curso c \n"
                + "left join Turma t \n"
                + "on c.id = t.idCurso \n"
                + "where c.id = ? and (t.idEscola = ? or idEscola is null)";
        Curso c = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");

                    c = buscarCurso(id);
                }
                return c;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return c;
        }
    }

    public Curso buscarCurso(long idBusca) {
        String sql = "select * from Curso where id = ? ";
        Curso c = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String sigla = rs.getString("sigla");
                    String tipo = rs.getString("tipo");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    c = new Curso(id, nome, sigla, tipo, dtCriacao, dtModificacao);
                }
                return c;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return c;
        }
    }

    public boolean alterarCurso(Curso curso, String coluna) {
        String sql = "update Curso set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("NOME")) {
                stmt.setString(1, curso.getNome());
            } else if (coluna.equals("SIGLA")) {
                stmt.setString(1, curso.getSigla());
            } else if (coluna.equals("TIPO")) {
                stmt.setString(1, curso.getTipo());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, curso.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirCurso(Curso curso) {
        String sql = "delete from Curso where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, curso.getId());

            stmt.execute();

            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("NÃO É POSSÍVEL EXCLUIR ESSE CURSO, EXISTE UMA TURMA CADASTRADA COM ELA");
            return false;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }
}
