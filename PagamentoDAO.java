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
import model.bean.Pagamento;
/**
 *
 * @author Aluno
 */
public class PagamentoDAO {
    public void create(Pagamento pag){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try{
            String query = "INSERT INTO pagamento(tipo, juros ) VALUES(?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, pag.getTipo());
            stmt.setDouble(2, pag.getJuros());
            
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Pagamento Cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Pagamento. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Pagamento> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Pagamento> listaPagamentos = new ArrayList();
        
        try{
            String query = "SELECT * FROM pagamento";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            
            while(rs.next()){
                Pagamento pag = new Pagamento();
                pag.setId(rs.getInt("id_pagamento"));
                pag.setTipo(rs.getString("tipo"));
                pag.setJuros(rs.getDouble("juros"));
                
                listaPagamentos.add(pag);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Pagamento. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaPagamentos;
    }
    public Pagamento read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try{
            String query = "SELECT * FROM pagamento WHERE id_pagamento = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if(rs.next()){
                Pagamento pag = new Pagamento();
                pag.setId(rs.getInt("id_pagamento"));
                pag.setTipo(rs.getString("tipo"));
                pag.setJuros(rs.getDouble("juros"));
                
                return pag;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Pagamentos. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }
    public void update(Pagamento pag){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE pagamento "
                    + "SET tipo  = ?, juros = ?,"
                    + "WHERE id_pagamento = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, pag.getTipo());
            stmt.setString(2, pag.getJuros());
            stmt.setInt(3, pag.getId());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Pagamento atualizado com sucesso");
        }
        
     
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Pagamento. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    public void destroy(Pagamento pag){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try{
            String query = "DELETE FROM pagamento WHERE id_pagamento = ? ";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, pag.getId());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Pagamento excluido com sucesso");
        }

        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Pagamento. Erro: "+ ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
