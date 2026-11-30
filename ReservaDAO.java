/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Reserva;

/**
 *
 * @author Aluno
 */
public class ReservaDAO {

    public void create(Reserva r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String query = "INSERT INTO reserva (valor_reserva, id_cliente, pacote_id_pacote, pagamento_id_pagamento) VALUES (?, ?, ?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, r.getValor_reserva());
            stmt.setInt(2, r.getCliente().getId());
            stmt.setInt(3, r.getPacote().getId());
            stmt.setInt(4, r.getPagamento().getId());
             
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Reserva cadastrada com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Reserva. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Reserva> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Reserva> listaReservas = new ArrayList<>();
        
        try {
            String query = "SELECT * FROM reserva";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Reserva r = new Reserva();
                r.setId_reserva(rs.getInt("id_reserva"));
                r.setValor_reserva(rs.getDouble("valor_reserva"));
                //para definir o atributo da associação(fk)
                ClienteDAO daoCliente = new ClienteDAO();
                Cliente c = daoCliente.read(rs.getInt("id_cliente"));
                f.setCliente(c);
                PacoteDAO daoPacote = new PacoteDAO();
                Pacote p = daoPacote.read(rs.getInt("pacote_id_pacote"));
                f.setPacote(p);
                PagamentoDAO daopagamento = new PagamentoDAO();
                Pagamento pag = daoPagamento.read(rs.getInt("pagamento_id_pagamento"));
                f.setpagamento(pag);
                
                listaReservas.add(r);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Reservas. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return listaReservas;
    }

    public Reserva read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM reserva WHERE id_reserva = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                Reserva r = new Reserva();
                r.setId_reserva(rs.getInt("id_reserva"));
                r.setValor_reserva(rs.getDouble("valor_reserva"));
                
                return r;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Reserva. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        return null;
    }

    public void update(Reserva r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try {
            String query = "UPDATE reserva SET valor_reserva = ? WHERE id_reserva = ?";
            stmt = con.prepareStatement(query);
            stmt.setDouble(1, r.getValor_reserva());
            stmt.setInt(2, r.getId_reserva());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Reserva atualizada com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Reserva. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Reserva r) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM reserva WHERE id_reserva = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, r.getId_reserva());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Reserva excluída com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Reserva. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}