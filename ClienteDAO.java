



package model.dao;

import java.sql.PreparedStatement;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Cliente;





public class ClienteDAO {
    public void create(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try{
            String query = "INSERT INTO cliente(cpf, telefone, nome, data_nasc) VALUES(?,?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getCpf());
            stmt.setString(2, c.getTelefone());
            stmt.setString(3, c.getNome());
            stmt.setDate(4, c.getDataNascimento() != null
                    ? new java.sql.Date(c.getDataNascimento().getTime())
                    : null);
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente Cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            throw new IllegalStateException("Falha ao cadastrar cliente: " + ex.getMessage(), ex);
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Cliente> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Cliente> listaClientes = new ArrayList();
        
        try{
            String query = "SELECT * FROM cliente";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Cliente c = new Cliente();
                c.setId(rs.getInt("id_cliente"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setNome(rs.getString("nome"));
                c.setDataNascimento(rs.getDate("data_nasc"));
                
                listaClientes.add(c);
            }
        }
        catch(SQLException ex) {
            throw new IllegalStateException("Falha ao consultar clientes: " + ex.getMessage(), ex);
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaClientes;
    }
    public Cliente read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM cliente WHERE id_cliente = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                Cliente c = new Cliente();
                c.setId(rs.getInt("id_cliente"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setNome(rs.getString("nome"));
                c.setDataNascimento(rs.getDate("data_nasc"));
                
                return c;
            }
        }
        catch(SQLException ex) {
            throw new IllegalStateException("Falha ao buscar cliente: " + ex.getMessage(), ex);
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
    public void update(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE cliente "
                    + "SET cpf = ?, telefone = ?, nome = ?, data_nasc = ? "
                    + "WHERE id_cliente = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getCpf());
            stmt.setString(2, c.getTelefone());
            stmt.setString(3, c.getNome());
            stmt.setDate(4, c.getDataNascimento() != null
                    ? new java.sql.Date(c.getDataNascimento().getTime())
                    : null);
            stmt.setInt(5, c.getId());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso");
        }
        
     
        catch(SQLException ex) {
            throw new IllegalStateException("Falha ao atualizar cliente: " + ex.getMessage(), ex);
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    public void destroy(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try{
            String query = "DELETE FROM cliente WHERE id_cliente = ? ";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, c.getId());
            

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente excluido com sucesso");
        }

        catch(SQLException ex) {
            throw new IllegalStateException("Falha ao excluir cliente: " + ex.getMessage(), ex);
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
