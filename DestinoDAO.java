/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;
import java.sql.PreparedStatement;
import conexao.Conexao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Cliente;
import model.bean.Destino;
/**
 *
 * @author Aluno
 */
public class DestinoDAO {
    public void create(Destino d){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try{
            String query = "INSERT INTO destino(nome, descricao) VALUES(?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, d.getNome());
            stmt.setString(2, d.getDescricao());
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Destino Cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Destino. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Destino> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Destino> listaDestinos = new ArrayList();
        
        try{
            String query = "SELECT * FROM destino";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Destino d = new Destino();
                d.setId(rs.getInt("id_destino"));
                d.setNome(rs.getString("nome"));
                d.setDescricao(rs.getString("descricao"));
                
                listaDestinos.add(d);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Destinos. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaDestinos;
    }
    public Destino read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM destino WHERE id_destino = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                Destino d = new Destino();
                d.setId(rs.getInt("id_destino"));
                d.setNome(rs.getString("nome"));
                d.setDescricao(rs.getString("descricao"));
                
                return d;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Destinos. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
    public void update(Destino d){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE destino "
                    + "SET nome  = ?, descricao = ?"
                    + "WHERE id_descricao = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, d.getNome());
            stmt.setString(2, d.getDescricao());
            stmt.setInt(3, d.getId());
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Destino atualizado com sucesso");
        }
        
     
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Destino. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    public void destroy(Destino d){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try{
            String query = "DELETE FROM cliente WHERE id_destino = ? ";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, d.getId());
            

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Destino excluido com sucesso");
        }

        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Destino. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
