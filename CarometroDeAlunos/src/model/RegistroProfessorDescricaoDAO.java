package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroProfessorDescricaoDAO {

    private RegistroProfessorDAO registroProfDAO;
    private AlunoDAO alunoDAO;

    public RegistroProfessorDescricaoDAO(RegistroProfessorDAO registroProfDAO, AlunoDAO alunoDAO) {
        this.registroProfDAO = registroProfDAO;
        this.alunoDAO = alunoDAO;
    }

    public boolean adicionarRegistroProfessorDescricao(RegistroProfessorDescricao rpd) {
        String sql = "insert into RegistroProfessorDescricao (idRegistroProfessor, idAluno, observacao, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, rpd.getRegistro().getId());
            stmt.setLong(2, rpd.getAluno().getId());
            stmt.setString(3, rpd.getObservacao());
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(rpd.getDtCriacao()));
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(rpd.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<RegistroProfessorDescricao> listarRegistroProfessorDescricao(Aluno aluno, Usuario usuario) {
        String sql = "select * from RegistroProfessorDescricao where idAluno = ?";
        List<RegistroProfessorDescricao> registrosProfessorDescricao = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, aluno.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idRegistroProfessor = rs.getLong("idRegistroProfessor");
                    RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistroProfessor, usuario);

                    String observacao = rs.getString("observacao");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    RegistroProfessorDescricao rpd = new RegistroProfessorDescricao(id, rp, aluno, observacao, dtCriacao, dtModificacao);
                    registrosProfessorDescricao.add(rpd);
                }
                return registrosProfessorDescricao;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public List<RegistroProfessorDescricao> listarRegistroProfessorDescricaoTurma(Turma turma, Usuario usuario) {
        String sql = "select * from RegistroProfessorDescricao rpd left join RegistroProfessor rp "
                + "on rp.id = rpd.idRegistroProfessor where rp.idTurma = ? order by idAluno";
        List<RegistroProfessorDescricao> registrosProfessorDescricao = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, turma.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idRegistroProfessor = rs.getLong("idRegistroProfessor");
                    RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistroProfessor, usuario);
                    
                    long idAluno = rs.getLong("idAluno");
                    Aluno aluno = alunoDAO.buscarAluno(idAluno);

                    String observacao = rs.getString("observacao");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    RegistroProfessorDescricao rpd = new RegistroProfessorDescricao(id, rp, aluno, observacao, dtCriacao, dtModificacao);
                    registrosProfessorDescricao.add(rpd);
                }
                return registrosProfessorDescricao;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public RegistroProfessorDescricao buscarRegistroProfessorDescricao(long idBusca, Usuario usuario) {
        String sql = "select rpd.id, rpd.idRegistroProfessor, rpd.idAluno, rpd.observacao, rpd.dtCriacao, rpd.dtModificacao"
                + " from RegistroProfessorDescricao rpd left join RegistroProfessor rp on rpd.idRegistroProfessor = rp.id"
                + " where rpd.id = ? and rp.idUsuario = ?";
        RegistroProfessorDescricao rpd = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, usuario.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    long id = rs.getLong("id");
                    long idRegistroProfessor = rs.getLong("idRegistroProfessor");
                    RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistroProfessor, usuario);

                    long idAluno = rs.getLong("idAluno");
                    Aluno aluno = alunoDAO.buscarAluno(idAluno);

                    String observacao = rs.getString("observacao");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    rpd = new RegistroProfessorDescricao(id, rp, aluno, observacao, dtCriacao, dtModificacao);
                }
                return rpd;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return rpd;
        }
    }

    public boolean alterarRegistroProfessorDescricao(RegistroProfessorDescricao rpd, String coluna) {
        String sql = "update RegistroProfessorDescricao set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("OBSERVACAO")) {
                stmt.setString(1, rpd.getObservacao());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, rpd.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirRegistroProfessor(RegistroProfessorDescricao rpd) {
        String sql = "delete from RegistroProfessorDescricao where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, rpd.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }
}
