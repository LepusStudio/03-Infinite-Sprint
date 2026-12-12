package br.edu.ifce.infinitesprint;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JogadorDAO {

    public JogadorSalvo buscarOuCriar(String nome, String avatarPadrao, boolean somPadrao) throws SQLException {
        String nomeLimpo = nome == null ? "" : nome.trim();
        if (nomeLimpo.isEmpty()) {
            throw new IllegalArgumentException("O nome do jogador não pode estar vazio.");
        }

        JogadorSalvo existente = buscarPorNome(nomeLimpo);
        if (existente != null) {
            return existente;
        }

        String sqlInsert = "INSERT INTO jogadores (nome, avatar_id, som_ativo) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nomeLimpo);
            ps.setString(2, (avatarPadrao == null || avatarPadrao.isBlank()) ? "1" : avatarPadrao.trim());
            ps.setBoolean(3, somPadrao);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return buscarPorId(rs.getInt(1));
                }
            }
        }

        JogadorSalvo criado = buscarPorNome(nomeLimpo);
        if (criado == null) {
            throw new SQLException("Falha ao recuperar jogador após inserção: " + nomeLimpo);
        }
        return criado;
    }

    public JogadorSalvo buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM jogadores WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearJogador(rs);
                }
            }
        }
        return null;
    }

    public JogadorSalvo buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM jogadores WHERE nome = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearJogador(rs);
                }
            }
        }
        return null;
    }

    public boolean atualizarAvatar(int jogadorId, String avatarId) throws SQLException {
        String sql = "UPDATE jogadores SET avatar_id = ?, atualizado_em = datetime('now','localtime') WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, avatarId);
            ps.setInt(2, jogadorId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean atualizarSom(int jogadorId, boolean somAtivo) throws SQLException {
        String sql = "UPDATE jogadores SET som_ativo = ?, atualizado_em = datetime('now','localtime') WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, somAtivo);
            ps.setInt(2, jogadorId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean registrarResultadoPartida(int jogadorId, int pontuacaoPartida) throws SQLException {
        String sql = "UPDATE jogadores " +
                     "SET total_partidas = total_partidas + 1, " +
                     "    atualizado_em = datetime('now','localtime'), " +
                     "    recorde_pontuacao = MAX(recorde_pontuacao, ?) " +
                     "WHERE id = ?";
        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Math.max(0, pontuacaoPartida));
            ps.setInt(2, jogadorId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<JogadorSalvo> listarRanking(int limite) throws SQLException {
        int lim = Math.max(1, Math.min(limite, 100));
        String sql = "SELECT * FROM jogadores ORDER BY recorde_pontuacao DESC, total_partidas ASC, nome ASC LIMIT ?";
        List<JogadorSalvo> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, lim);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearJogador(rs));
                }
            }
        }
        return lista;
    }

    private JogadorSalvo mapearJogador(ResultSet rs) throws SQLException {
        return new JogadorSalvo(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("avatar_id"),
                rs.getBoolean("som_ativo"),
                rs.getInt("recorde_pontuacao"),
                rs.getInt("total_partidas"),
                rs.getTimestamp("criado_em"),
                rs.getTimestamp("atualizado_em")
        );
    }
}