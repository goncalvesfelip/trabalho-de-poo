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

public class PessoaDAO {

    public boolean adicionarPessoa(Pessoa p) {
        String sql = "insert into Pessoa (nome, nascimento, telefone, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setDate(2, java.sql.Date.valueOf(p.getNascimento()));
            stmt.setString(3, p.getTelefone());
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(p.getDtCriacao()));
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(p.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Pessoa> listarPessoas() {
        String sql = "select * from Pessoa";
        List<Pessoa> pessoas = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                long id = rs.getLong("id");
                String nome = rs.getString("nome");

                Date dt = rs.getDate("nascimento");
                LocalDate nascimento = dt.toLocalDate();

                String telefone = rs.getString("telefone");

                Timestamp ts1 = rs.getTimestamp("dtCriacao");
                LocalDateTime dtCriacao = ts1.toLocalDateTime();

                Timestamp ts2 = rs.getTimestamp("dtModificacao");
                LocalDateTime dtModificacao = ts2.toLocalDateTime();

                Pessoa p = new Pessoa(id, nome, nascimento, telefone, dtCriacao, dtModificacao);
                pessoas.add(p);
            }
            return pessoas;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }

    public Pessoa buscarPessoa(long idBusca) {
        String sql = "select * from Pessoa where id = ? ";
        Pessoa p = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setLong(1, idBusca);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");

                    Date dt = rs.getDate("nascimento");
                    LocalDate nascimento = dt.toLocalDate();

                    String telefone = rs.getString("telefone");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    p = new Pessoa(id, nome, nascimento, telefone, dtCriacao, dtModificacao);
                }
                return p;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return p;
        }
    }

    public boolean alterarPessoa(Pessoa p, String coluna) {
        String sql = "update Pessoa set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("TELEFONE")) {
                stmt.setString(1, p.getTelefone());
            } else if (coluna.equals("NOME")) {
                stmt.setString(1, p.getNome());
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, p.getId());

            stmt.execute();

            return true;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirPessoa(Pessoa p) {
        String sql = "delete from Pessoa where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, p.getId());

            stmt.execute();

            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("\nNÃO É POSSÍVEL EXCLUIR ESSA PESSOA, EXISTE UM USUÁRIO CADASTRADO COM ELA");
            return false;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }
}
