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
import model.bean.Pacote;
/**
 *
 * @author Aluno
 */
public class PacoteDAO {
    public void create(Pacote p){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try{
            String query = "INSERT INTO pacote(duracao, roteiro, titulo ) VALUES(?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, p.getDuracao());
            stmt.setString(2, p.getRoteiro());
            stmt.setString(3, p.getTitulo());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Pacote Cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Pacote. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Pacote> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Pacote> listaPacotes = new ArrayList();
        
        try{
            String query = "SELECT * FROM pacote";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Pacote p = new Pacote();
                p.setId(rs.getInt("id_pacote"));
                p.setDuracao(rs.getInt("duracao"));
                p.setRoteiro(rs.getString("roteiro"));
                p.setTitulo(rs.getString("Titulo"));
               
                listaPacotes.add(p);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Pacotes. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaPacotes;
    }
    public Pacote read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM pacote WHERE id_pacote = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                Pacote p = new Pacote();
                p.setId(rs.getInt("id_pacote"));
                p.setDuracao(rs.getInt("Duracao"));
                p.setRoteiro(rs.getString("roteiro"));
                p.setTitulo(rs.getString("titulo"));
                
                
                return p;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Pacotes. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
    public void update(Pacote p){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE pacote "
                    + "SET duracao  = ?, roteiro = ?, titulo = ?"
                    + "WHERE id_pacote = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, p.getDuracao());
            stmt.setString(2, p.getRoteiro());
            stmt.setString(3, p.getTitulo());
            stmt.setInt(4, p.getId());
            
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Pacote atualizado com sucesso");
        }
        
     
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Pacote. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    public void destroy(Pacote p){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try{
            String query = "DELETE FROM pacote WHERE id_pacote = ? ";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, p.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Pacote excluido com sucesso");
        }

        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Pacote. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
