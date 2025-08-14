package model;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    private PessoaDAO pessoaDAO;
    private EscolaDAO escolaDAO;

    public UsuarioDAO(PessoaDAO pessoaDAO, EscolaDAO escolaDAO) {
        this.pessoaDAO = pessoaDAO;
        this.escolaDAO = escolaDAO;
    }

    public boolean adicionarUsuario(Usuario u) {
        String sql = "insert into Usuario (idPessoa, idEscola, login, senha, tipo, dtCriacao, dtModificacao) values (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, u.getPessoa().getId());
            stmt.setLong(2, u.getEscola().getId());
            stmt.setString(3, u.getLogin());
            stmt.setString(4, u.getSenha());
            stmt.setString(5, u.getTipo());
            stmt.setTimestamp(6, java.sql.Timestamp.valueOf(u.getDtCriacao()));
            stmt.setTimestamp(7, java.sql.Timestamp.valueOf(u.getDtCriacao()));

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public List<Usuario> listarUsuarios(Escola e) {
        String sql = "select * from Usuario where idEscola = ? or idEscola is null";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, e.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idPessoa = rs.getLong("idPessoa");
                    Pessoa p = pessoaDAO.buscarPessoa(idPessoa);

                    long idEscola = rs.getLong("idEscola");
                    Escola es = escolaDAO.buscarEscola(idEscola);

                    String login = rs.getString("login");
                    String senha = rs.getString("senha");
                    String tipo = rs.getString("tipo");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    Usuario u = new Usuario(id, p, es, login, senha, tipo, dtCriacao, dtModificacao);
                    usuarios.add(u);
                }
                return usuarios;
            }
        } catch (SQLException ex) {
            System.out.println(ex);
            return null;
        }
    }

    public Usuario buscarUsuario(long idBusca, Escola e) {
        String sql = "select * from Usuario where id = ? and (idEscola = ? or idEscola is null)";
        Usuario u = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, idBusca);
            stmt.setLong(2, e.getId());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idPessoa = rs.getLong("idPessoa");
                    Pessoa p = pessoaDAO.buscarPessoa(idPessoa);

                    long idEscola = rs.getLong("idEscola");
                    Escola es = escolaDAO.buscarEscola(idEscola);

                    String login = rs.getString("login");
                    String senha = rs.getString("senha");
                    String tipo = rs.getString("tipo");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    u = new Usuario(id, p, es, login, senha, tipo, dtCriacao, dtModificacao);
                }
                return u;
            } 
        } catch (SQLException ex) {
            System.out.println(ex);
            return u;
        }
    }

    public boolean alterarUsuario(Usuario u, String coluna) {
        String sql = "update Usuario set " + coluna + " = ?, dtModificacao = ? where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            if (coluna.equals("LOGIN")) {
                stmt.setString(1, u.getLogin());
            } else if (coluna.equals("SENHA")) {
                stmt.setString(1, u.getSenha());
            } else if (coluna.equals("IDESCOLA")) {
                if (u.getEscola() == null) {
                    stmt.setNull(1, Types.BIGINT);
                } else {
                    stmt.setLong(1, u.getEscola().getId());
                }
            } else {
                return false;
            }

            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.setLong(3, u.getId());

            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean excluirUsuario(Usuario u) {
        String sql = "delete from Usuario where id = ?";

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, u.getId());

            stmt.execute();

            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("\nNÃO É POSSÍVEL EXCLUIR ESSA USUÁRIO, EXISTE UM REGISTRO CADASTRADO COM ELE");
            return false;
        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    public String criptografarSenha(String original) {
        String senha = null;
        try {
            MessageDigest algorithm = MessageDigest.getInstance("SHA-256");
            byte messageDigest[] = algorithm.digest(original.getBytes("UTF-8"));

            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                hexString.append(String.format("%02X", 0xFF & b));
            }
            senha = hexString.toString();

        } catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }
        return senha;
    }

    public Usuario verificarLoginUsuario(Usuario userLogin) {
        String sql = "select * from Usuario where login = ? and senha  = ?";
        Usuario u = null;

        try (Connection connection = new ConnectionFactory().getConnection(); PreparedStatement stmt = connection.prepareStatement(sql);) {

            stmt.setString(1, userLogin.getLogin());
            stmt.setString(2, userLogin.getSenha());

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    long id = rs.getLong("id");
                    long idPessoa = rs.getLong("idPessoa");
                    Pessoa p = pessoaDAO.buscarPessoa(idPessoa);

                    long idEscola = rs.getLong("idEscola");
                    Escola es = escolaDAO.buscarEscola(idEscola);

                    String login = rs.getString("login");
                    String senha = rs.getString("senha");
                    String tipo = rs.getString("tipo");

                    Timestamp ts1 = rs.getTimestamp("dtCriacao");
                    LocalDateTime dtCriacao = ts1.toLocalDateTime();

                    Timestamp ts2 = rs.getTimestamp("dtModificacao");
                    LocalDateTime dtModificacao = ts2.toLocalDateTime();

                    u = new Usuario(id, p, es, login, senha, tipo, dtCriacao, dtModificacao);
                }
                return u;
            } 
        } catch (SQLException e) {
            System.out.println(e);
            return u;
        }
    }
}
