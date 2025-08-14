package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

    private AlunoDAO alunoDAO;
    private TurmaDAO turmaDAO;

    public MatriculaDAO(AlunoDAO alunoDAO, TurmaDAO turmaDAO) {
        this.alunoDAO = alunoDAO;
        this.turmaDAO = turmaDAO;
    }

    public boolean adicionarMatricula(Matricula matricula) {
        String sql = "insert into Matricula (idAluno, idTurma, dtCriacao, dtModificacao) values (?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, matricula.getAluno().getId());
            stmt.setLong(2, matricula.getTurma().getId());
            stmt.setTimestamp(3, java.sql.Timestamp.valueOf(matricula.getDtCriacao()));
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(matricula.getDtCriacao()));

            stmt.execute();

            return true;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Matricula> listarMatriculas(Escola escolaUser) {
        String sql = "select m.id, m.idAluno, m.idTurma, m.dtCriacao, m.dtModificacao from Matricula m "
                + "left join Turma t on m.idTurma = t.id "
                + "where t.idEscola = ? or t.idEscola is null";

        List<Matricula> matriculas = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idAluno = rs.getLong("idAluno");
                    Aluno aluno = alunoDAO.buscarAluno(idAluno);

                    long idTurma = rs.getLong("idTurma");
                    Turma turma = turmaDAO.buscarTurma(idTurma, escolaUser);

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    Matricula m = new Matricula(id, aluno, turma, dtCriacao, dtModificacao);
                    matriculas.add(m);
                }
                return matriculas;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public Matricula filtrarMatriculas(long idBusca, Escola escolaUser) {
        String sql = "select m.id, m.idAluno, m.idTurma, m.dtCriacao, m.dtModificacao from Matricula m "
                + "left join Turma t on m.idTurma = t.id "
                + "where m.id = ? and (t.idEscola = ? or t.idEscola is null)";

        Matricula matricula = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, escolaUser.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    long id = rs.getLong("id");

                    matricula = buscarMatricula(id, escolaUser);
                }
            }
            return matricula;
        } catch (SQLException e) {
            System.out.println(e);
            return matricula;
        }
    }

    public Matricula buscarMatricula(long idBusca, Escola escolaUser) {
        String sql = "select * from Matricula where id = ? ";
        Matricula m = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idAluno = rs.getLong("idAluno");
                    Aluno aluno = alunoDAO.buscarAluno(idAluno);

                    long idTurma = rs.getLong("idTurma");
                    Turma turma = turmaDAO.buscarTurma(idTurma, escolaUser);

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    m = new Matricula(id, aluno, turma, dtCriacao, dtModificacao);
                }
                return m;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public boolean alterarMatriculaAlunoPorAluno(Matricula matricula, String coluna) {
        String sql = "update Matricula set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("IDTURMA")) {
                stmt.setLong(1, matricula.getTurma().getId());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, matricula.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean alterarMatriculaTurmaInteira(Turma turmaAlvo, Turma turmaDestino, String coluna) {
        String sql = "update Matricula set " + coluna + " = ?, dtModificacao = ? where idTurma = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("IDTURMA")) {
                stmt.setLong(1, turmaDestino.getId());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, turmaAlvo.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirMatricula(Matricula matricula) {
        String sql = "delete from Matricula where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, matricula.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean verificarMatriculaExistente(Aluno alunoVerificar) {
        String sql = "select id from Matricula where idAluno = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, alunoVerificar.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
                return false;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }
}
