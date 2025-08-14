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

public class EscolaDAO {

    public boolean adicionarEscola(Escola escola) {
        String sql = "insert into Escola (nome, cidade, telefone, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, escola.getNome());
            stmt.setString(2, escola.getCidade());
            stmt.setString(3, escola.getTelefone());
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(escola.getDtCriacao()));
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(escola.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Escola> listarEscolas() {
        String sql = "select * from Escola";
        List<Escola> escolas = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                long id = rs.getLong("id");
                String nome = rs.getString("nome");
                String cidade = rs.getString("cidade");
                String telefone = rs.getString("telefone");

                Timestamp ts1 = rs.getTimestamp("dtCriacao");
                LocalDateTime dtCriacao = ts1.toLocalDateTime();

                Timestamp ts2 = rs.getTimestamp("dtModificacao");
                LocalDateTime dtModificacao = ts2.toLocalDateTime();

                Escola es = new Escola(id, nome, cidade, telefone, dtCriacao, dtModificacao);
                escolas.add(es);
            }
            return escolas;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public Escola buscarEscola(long idBusca) {
        String sql = "select * from Escola where id = ? ";
        Escola es = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String cidade = rs.getString("cidade");
                    String telefone = rs.getString("telefone");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    es = new Escola(id, nome, cidade, telefone, dtCriacao, dtModificacao);
                }
                return es;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public boolean alterarEscola(Escola escolaAlterar, String coluna) {
        String sql = "update Escola set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("NOME")) {
                stmt.setString(1, escolaAlterar.getNome());
            } else if (coluna.equals("CIDADE")) {
                stmt.setString(1, escolaAlterar.getCidade());
            } else if (coluna.equals("TELEFONE")) {
                stmt.setString(1, escolaAlterar.getTelefone());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, escolaAlterar.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirEscola(Escola escola) {
        String sql = "delete from Escola where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, escola.getId());

            stmt.execute();

            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("NÃO É POSSÍVEL EXCLUIR ESSA ESCOLA, EXISTE UM USUÁRIO/TURMA/VIDA ACADEMICA CADASTRADO NELA");
            return false;
        } catch (SQLException e) {
            return false;
        }
    }
}
