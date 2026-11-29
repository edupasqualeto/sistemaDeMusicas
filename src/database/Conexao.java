package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexao {
    private Connection con;

    public Conexao() {
        String driver = "org.postgresql.Driver";
        String user = "postgres";
        String senha = "123";
        String url = "jdbc:postgresql://localhost:5432/blogmusik";

        try {
            Class.forName(driver);
            this.con = DriverManager.getConnection(url, user, senha);
        } catch (ClassNotFoundException ex) {
            System.err.println("Erro: Driver do PostgreSQL não encontrado.");
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
            System.exit(1);
        } catch (SQLException ex) {
            System.err.println("Erro ao conectar ao banco de dados. Verifique URL, usuário, senha ou se o PostgreSQL está rodando.");
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
            System.exit(1);
        }
    }

    public Connection getConnection() {
        return con;
    }

    public void closeConnection() {
        try {
            if (this.con != null && !this.con.isClosed()) {
                this.con.close();
            }
        } catch (SQLException ex) {
            System.err.println("Erro ao fechar a conexão com o banco de dados.");
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}