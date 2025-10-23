package com.agenda.infraestructure;

import java.sql.*;

public class Database {
    private static final Database INSTANCE = new Database();
    public static Database getInstance() { return INSTANCE; }

    private final String url;

    private Database() {
        // DB em arquivo na pasta do projeto; sem servidor
        this.url = getenv("DB_URL", "jdbc:h2:file:./agenda;MODE=MySQL;DATABASE_TO_UPPER=false;AUTO_SERVER=TRUE");
        try { Class.forName("org.h2.Driver"); }
        catch (ClassNotFoundException e) { throw new RuntimeException("Driver H2 não encontrado no classpath", e); }
        init();
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url);
    }

    // Cria a tabela se não existir (idempotente)
    private void init() {
        String ddl = "CREATE TABLE IF NOT EXISTS contato (" +
                "id CHAR(36) PRIMARY KEY, " +
                "nome VARCHAR(100) NOT NULL, " +
                "telefone VARCHAR(20) NOT NULL, " +
                "email VARCHAR(100), " +
                "favorito BOOLEAN NOT NULL DEFAULT FALSE" +
                ");";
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
