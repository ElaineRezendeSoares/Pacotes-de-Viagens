



package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;





public class Conexao {
    
    private static final String URL_PADRAO = "jdbc:mysql://localhost:3306/bd_viagens";
    
    public static Connection getConexao() {
        try {
            String url = System.getProperty("agencia.db.url",
                    System.getenv().getOrDefault("AGENCIA_DB_URL", URL_PADRAO));
            String usuario = System.getProperty("agencia.db.user",
                    System.getenv().getOrDefault("AGENCIA_DB_USER", "root"));
            String senha = System.getProperty("agencia.db.password",
                    System.getenv().getOrDefault("AGENCIA_DB_PASSWORD", "nani"));
            return DriverManager.getConnection(url, usuario, senha);
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
            throw new IllegalStateException(
                    "Não foi possível conectar ao MySQL. Configure AGENCIA_DB_URL, "
                    + "AGENCIA_DB_USER e AGENCIA_DB_PASSWORD e confirme que o banco bd_viagens existe.",
                    ex);
        } 
    }
    
    public static void fecharConexao(Connection con) {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void fecharConexao(Connection con, PreparedStatement stmt) {
        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
        fecharConexao(con);
    }
    
    public static void fecharConexao(Connection con, PreparedStatement stmt, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexao.class.getName()).log(Level.SEVERE, null, ex);
        }
        fecharConexao(con, stmt);
    }
}
