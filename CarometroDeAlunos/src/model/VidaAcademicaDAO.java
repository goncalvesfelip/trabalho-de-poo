package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VidaAcademicaDAO {

    private AlunoDAO alunoDAO;
    private TurmaDAO turmaDAO;

    public VidaAcademicaDAO(AlunoDAO alunoDAO, TurmaDAO turmaDAO) {
        this.alunoDAO = alunoDAO;
        this.turmaDAO = turmaDAO;
    }

    public boolean adicionarVidaAcademica(VidaAcademica vidaAcademica) {
        String sql = "insert into VidaAcademica (tipo, idAluno, idTurma, descricao, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, vidaAcademica.getTipo());
            stmt.setLong(2, vidaAcademica.getAluno().getId());
            stmt.setLong(3, vidaAcademica.getTurma().getId());
            stmt.setString(4, vidaAcademica.getDescricao());
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(vidaAcademica.getDtCriacao()));
            stmt.setTimestamp(6, java.sql.Timestamp.valueOf(vidaAcademica.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<VidaAcademica> listarVidaAcademica(Aluno aluno, Escola escolaUser) {
        String sql = "select * from VidaAcademica where idAluno = ? order by dtCriacao";

        List<VidaAcademica> vidasAcademicas = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, aluno.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String tipo = rs.getString("tipo");
                    long idAluno = rs.getLong("idAluno");
                    Aluno a = alunoDAO.buscarAluno(idAluno);

                    long idTurma = rs.getLong("idTurma");
                    Turma t = turmaDAO.buscarTurma(idTurma, escolaUser);

                    String descricao = rs.getString("descricao");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    VidaAcademica va  = new VidaAcademica(id, tipo, a, t, descricao, dtCriacao, dtModificacao);
                    vidasAcademicas.add(va);
                }
                return vidasAcademicas;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public VidaAcademica buscarVidaAcademica(long idBusca, Turma turma) {
        String sql = "select * from VidaAcademica where id = ? and idTurma = ?";
        VidaAcademica va  = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, turma.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String tipo = rs.getString("tipo");
                    long idAluno = rs.getLong("idAluno");
                    Aluno aluno = alunoDAO.buscarAluno(idAluno);

                    long idTurma = rs.getLong("idTurma");
                    Turma turmaT = turmaDAO.buscarTurma(idTurma, turma.getEscola());

                    String descricao = rs.getString("descricao");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    va  = new VidaAcademica(id, tipo, aluno, turmaT, descricao, dtCriacao, dtModificacao);
                }
                return va;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return va;
        }
    }

    public boolean alterarVidaAcademica(VidaAcademica va, String coluna) {
        String sql = "update VidaAcademica set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("TIPO")) {
                stmt.setString(1, va.getTipo());
            } else if (coluna.equals("DESCRICAO")) {
                stmt.setString(1, va.getDescricao());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, va.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirVidaAcademica(VidaAcademica va) {
        String sql = "delete from VidaAcademica where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, va.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<VidaAcademica> relatorioVidaAcademica(long idBusca, Escola escolaUser) {
        String sql = "select * from VidaAcademica where idAluno = ?";
        List<VidaAcademica> vidasAcademicas = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String tipo = rs.getString("tipo");
                    long idAluno = rs.getLong("idAluno");
                    Aluno a = alunoDAO.buscarAluno(idAluno);

                    long idTurma = rs.getLong("idTurma");
                    Turma t = turmaDAO.buscarTurma(idTurma, escolaUser);

                    String descricao = rs.getString("descricao");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    VidaAcademica va  = new VidaAcademica(id, tipo, a, t, descricao, dtCriacao, dtModificacao);
                }
                return vidasAcademicas;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return vidasAcademicas;
        }
    }
}
