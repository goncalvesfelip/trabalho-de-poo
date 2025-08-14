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

public class TurmaDAO {

    private CursoDAO cursoDAO;
    private EscolaDAO escolaDAO;

    public TurmaDAO(CursoDAO cursoDAO, EscolaDAO escolaDAO) {
        this.cursoDAO = cursoDAO;
        this.escolaDAO = escolaDAO;
    }

    public boolean adicionarTurma(Turma turma) {
        String sql = "insert into Turma (nome, idCurso, idEscola, periodo, status, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, turma.getNome());
            stmt.setLong(2, turma.getCurso().getId());
            stmt.setLong(3, turma.getEscola().getId());
            stmt.setString(4, turma.getPeriodo());
            stmt.setString(5, turma.getStatus());
            stmt.setTimestamp(6, java.sql.Timestamp.valueOf(turma.getDtCriacao()));
            stmt.setTimestamp(7, java.sql.Timestamp.valueOf(turma.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Turma> listarTurmas(Escola escolaUser) {
        String sql = "select * from Turma where idEscola = ?";
        List<Turma> turmas = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");

                    long idCurso = rs.getLong("idCurso");
                    Curso curso = cursoDAO.buscarCurso(idCurso);

                    long idEscola = rs.getLong("idEscola");
                    Escola escola = escolaDAO.buscarEscola(idEscola);

                    String periodo = rs.getString("periodo");
                    String status = rs.getString("status");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    Turma turma = new Turma(id, nome, curso, escola, periodo, status, dtCriacao, dtModificacao);
                    turmas.add(turma);
                }
                return turmas;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public Turma buscarTurma(long idBusca, Escola escolaUser) {
        String sql = "select * from Turma where id = ? and idEscola = ?";
        Turma turma = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");

                    long idCurso = rs.getLong("idCurso");
                    Curso curso = cursoDAO.buscarCurso(idCurso);

                    long idEscola = rs.getLong("idEscola");
                    Escola escola = escolaDAO.buscarEscola(idEscola);

                    String periodo = rs.getString("periodo");
                    String status = rs.getString("status");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    turma = new Turma(id, nome, curso, escola, periodo, status, dtCriacao, dtModificacao);
                }
                return turma;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public boolean alterarTurma(Turma turma, String coluna) {
        String sql = "update Turma set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("NOME")) {
                stmt.setString(1, turma.getNome());
            } else if (coluna.equals("PERIODO")) {
                stmt.setString(1, turma.getPeriodo());
            } else if (coluna.equals("STATUS")) {
                stmt.setString(1, turma.getStatus());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, turma.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirTurma(Turma turma) {
        String sql = "delete from Turma where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, turma.getId());

            stmt.execute();

            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("\nNÃO É POSSÍVEL EXCLUIR ESSA TURMA, EXISTE UMA MATRÍCULA/VIDA ACADEMICA CADASTRADO NELA");
            return false;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean alterarPeriodoTurma(Turma turma) {
        String sql = "update Turma set periodo = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (turma.getCurso().getTipo().equals("SUPERIOR")) {
                String periodo = turma.getPeriodo();

                String[] infoPeriodo = periodo.split("-");
                int ano = Integer.parseInt(infoPeriodo[0]);
                int semestre = Integer.parseInt(infoPeriodo[1]);

                if (semestre == 2) {
                    ano++;
                    semestre = 1;
                } else {
                    semestre++;
                }

                periodo = ano + "-" + semestre;
                stmt.setString(1, periodo);
                stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
                stmt.setLong(3, turma.getId());

                stmt.execute();

                return true;
            } else {
                String periodo = turma.getPeriodo();
                int ano = Integer.parseInt(periodo);
                ano++;
                periodo = Integer.toString(ano);

                stmt.setString(1, periodo);
                stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
                stmt.setLong(3, turma.getId());

                stmt.execute();

                return true;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }
}
