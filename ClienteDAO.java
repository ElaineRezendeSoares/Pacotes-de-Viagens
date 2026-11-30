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

/**
 *
 * @author Aluno
 */
public class ClienteDAO {
    public void create(Cliente c){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try{
            String query = "INSERT INTO cliente(cpf, telefone, nome ) VALUES(?,?,?)";//removi data nasc
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getCpf());
            stmt.setString(2, c.getTelefone());
            stmt.setString(3, c.getNome());
            //stmt.setDate(4, c.getDataNascimento());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente Cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Cliente. Erro: "+ ex.getMessage());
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
                //c.setDataNascimento(rs.getDate("data_nasc"));
                
                listaClientes.add(c);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Clientes. Erro: "+ ex.getMessage());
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
                //c.setDataNascimento(rs.getDate("data_nasc"));
                
                return c;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Clientes. Erro: "+ ex.getMessage());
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
                    + "SET cpf  = ?, telefone = ?, nome = ?"
                    + "WHERE id_cliente = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, c.getCpf());
            stmt.setString(2, c.getTelefone());
            stmt.setString(3, c.getNome());
            stmt.setInt(4, c.getId());
            
            //SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
            //try{
             //   java.util.Date dataAnalisada = sdf.parse(4, get.dataNascimento());
               
           // } catch ()
            
            
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso");
        }
        
     
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Cliente. Erro: "+ ex.getMessage());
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
            //stmt.setDate(4, c.getDataNascimento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente excluido com sucesso");
        }

        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Cliente. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
