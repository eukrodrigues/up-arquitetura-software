package com.agenda.infraestructure;

import com.agenda.domain.Contato;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ContatoRepository {
    private final Database db = Database.getInstance();

    public Contato salvar(Contato c) {
        final String sql = "MERGE INTO contato (id, nome, telefone, email, favorito) KEY(id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getId().toString());
            ps.setString(2, c.getNome());
            ps.setString(3, c.getTelefone());
            if (c.getEmail() == null || c.getEmail().isEmpty()) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, c.getEmail());
            }
            ps.setBoolean(5, c.isFavorito());

            ps.executeUpdate();
            return c;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar: " + e.getMessage(), e);
        }
    }

    public List<Contato> findAll() {
        final String sql = "SELECT id, nome, telefone, email, favorito FROM contato";
        List<Contato> out = new ArrayList<>();
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar: " + e.getMessage(), e);
        }
    }

    private Contato map(ResultSet rs) throws SQLException {
        UUID id = UUID.fromString(rs.getString("id"));
        String nome = rs.getString("nome");
        String telefone = rs.getString("telefone");
        String email = rs.getString("email");
        boolean favorito = rs.getBoolean("favorito"); // no H2 usamos BOOLEAN
        return new Contato(id, nome, telefone, email, favorito);
    }
}
