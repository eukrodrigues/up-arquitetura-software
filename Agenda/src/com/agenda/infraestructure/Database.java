package com.agenda.infraestructure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static final Database INSTANCE = new Database();
    public static Database getInstance() { return INSTANCE; }

    private final String url;
    private final String user;
    private final String password;

    private Database() {
        this.url = getenv("DB_URL", "jdbc:mysql://localhost:3306/agenda?useSSL=false&serverTimezone=UTC");
        this.user = getenv("DB_USER", "root");
        this.password = getenv("DB_PASSWORD", "");
        try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (ClassNotFoundException ignored) {}
        init();
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    // Cria a tabela se não existir (idempotente)
    private void init() {
        String ddl = "CREATE TABLE IF NOT EXISTS contato (" +
                "id CHAR(36) PRIMARY KEY, " +
                "nome VARCHAR(100) NOT NULL, " +
                "telefone VARCHAR(20) NOT NULL, " +
                "email VARCHAR(100), " +
                "favorito NUMBER NOT NULL DEFAULT 0"+
                ") ENGINE=InnoDB";
        try (Connection c = getConnection(); Statement st = c.createStatement()) {
            st.executeUpdate(ddl);
        } catch (SQLException e) {
            throw new RuntimeException("Falha ao inicializar o schema: " + e.getMessage(), e);
        }
    }

    private static String getenv(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isEmpty()) ? def : v;
    }
}
