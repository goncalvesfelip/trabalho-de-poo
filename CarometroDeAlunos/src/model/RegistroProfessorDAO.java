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

public class RegistroProfessorDAO {

    private UsuarioDAO usuarioDAO;
    private TurmaDAO turmaDAO;

    public RegistroProfessorDAO(UsuarioDAO usuarioDAO, TurmaDAO turmaDAO) {
        this.usuarioDAO = usuarioDAO;
        this.turmaDAO = turmaDAO;
    }

    public boolean adicionarRegistroProfessor(RegistroProfessor rp) {
        String sql = "insert into RegistroProfessor (idUsuario, idTurma, periodo, disciplina, revisaoGeral, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, rp.getProfessor().getId());
            stmt.setLong(2, rp.getTurma().getId());
            stmt.setString(3, rp.getPeriodo());
            stmt.setString(4, rp.getDisciplina());
            stmt.setString(5, rp.getRevisaoGeral());
            stmt.setTimestamp(6, java.sql.Timestamp.valueOf(rp.getDtCriacao()));
            stmt.setTimestamp(7, java.sql.Timestamp.valueOf(rp.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<RegistroProfessor> listarRegistroProfessor(Usuario usuario) {
        String sql = "select * from RegistroProfessor where idUsuario = ?";
        List<RegistroProfessor> registrosProfessor = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, usuario.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idUsuario = rs.getLong("idUsuario");
                    Usuario u = usuarioDAO.buscarUsuario(idUsuario, usuario.getEscola());

                    long idTurma = rs.getLong("idTurma");
                    Turma t = turmaDAO.buscarTurma(idTurma, usuario.getEscola());

                    String periodo = rs.getString("periodo");
                    String disciplina = rs.getString("disciplina");
                    String revisaoGeral = rs.getString("revisaoGeral");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    RegistroProfessor rp = new RegistroProfessor(id, usuario, t, periodo, disciplina, revisaoGeral, dtCriacao, dtModificacao);
                    registrosProfessor.add(rp);
                }
                return registrosProfessor;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public RegistroProfessor buscarRegistroProfessor(long idBusca, Usuario usuario) {
        String sql = "select * from RegistroProfessor where id = ? and idUsuario = ?";
        RegistroProfessor rp = null;

        try (Connection connection = new ConnectionFactory().getConnection(); 
                PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, usuario.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idUsuario = rs.getLong("idUsuario");
                    Usuario u = usuarioDAO.buscarUsuario(idUsuario, usuario.getEscola());

                    long idTurma = rs.getLong("idTurma");
                    Turma t = turmaDAO.buscarTurma(idTurma, usuario.getEscola());

                    String periodo = rs.getString("periodo");
                    String disciplina = rs.getString("disciplina");
                    String revisaoGeral = rs.getString("revisaoGeral");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();
                  

                    rp = new RegistroProfessor(id, u, t, periodo, disciplina, revisaoGeral, dtCriacao, dtModificacao);
                    if (rp == null) {
                        System.out.println("\n\nJA ERAAAAAAAAAAA\n\n");
                    }

                }
                return rp;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return rp;
        }
    }

    public boolean alterarRegistroProfessor(RegistroProfessor rp, String coluna) {
        String sql = "update RegistroProfessor set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("PERIODO")) {
                stmt.setString(1, rp.getPeriodo());
            } else if (coluna.equals("DISCIPLINA")) {
                stmt.setString(1, rp.getDisciplina());
            } else if (coluna.equals("REVISAOGERAL")) {
                stmt.setString(1, rp.getRevisaoGeral());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, rp.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirRegistroProfessor(RegistroProfessor rp) {
        String sql = "delete from RegistroProfessor where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, rp.getId());

            stmt.execute();

            return true;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("\nNÃO É POSSÍVEL EXCLUIR ESSE REGISTRO, EXISTE UM REGISTRO DESCRICAO CADASTRADO COM ELE");
            return false;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<RegistroProfessor> relatorioRegistroProfessor(Turma turma, Usuario usuario) {
        String sql = "select * from RegistroProfessor where idTurma = ? order by dtCriacao";
        List<RegistroProfessor> registrosProfessor = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, turma.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idUsuario = rs.getLong("idUsuario");
                    Usuario u = usuarioDAO.buscarUsuario(idUsuario, usuario.getEscola());

                    long idTurma = rs.getLong("idTurma");
                    Turma t = turmaDAO.buscarTurma(idTurma, usuario.getEscola());

                    String periodo = rs.getString("periodo");
                    String disciplina = rs.getString("disciplina");
                    String revisaoGeral = rs.getString("revisaoGeral");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    RegistroProfessor rp = new RegistroProfessor(id, u, t, periodo, disciplina, revisaoGeral, dtCriacao, dtModificacao);
                    registrosProfessor.add(rp);
                }
                return registrosProfessor;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return registrosProfessor;
        }
    }
}
