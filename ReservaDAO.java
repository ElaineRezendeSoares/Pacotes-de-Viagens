package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.bean.Cliente;
import model.bean.Pacote;
import model.bean.Pagamento;
import model.bean.Reserva;

public class ReservaDAO {

    private static final String SELECT_RESERVAS
            = "SELECT r.id_reserva, r.data_reserva, r.data_limite_pagamento, r.valor_reserva, "
            + "c.id_cliente, c.cpf, c.telefone, c.nome AS cliente_nome, c.data_nasc, "
            + "p.id_pacote, p.titulo, pag.id_pagamento, pag.tipo, pag.juros "
            + "FROM reserva r "
            + "JOIN cliente c ON c.id_cliente = r.id_cliente "
            + "JOIN pacote p ON p.id_pacote = r.pacote_id_pacote "
            + "JOIN pagamento pag ON pag.id_pagamento = r.pagamento_id_pagamento ";

    public void create(Reserva reserva) {
        String sql = "INSERT INTO reserva(data_reserva, data_limite_pagamento, valor_reserva, "
                + "id_cliente, pacote_id_pacote, pagamento_id_pagamento) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            preencherReserva(stmt, reserva);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao cadastrar reserva: " + ex.getMessage(), ex);
        }
    }

    public ArrayList<Reserva> read() {
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(SELECT_RESERVAS + "ORDER BY r.id_reserva");
                ResultSet rs = stmt.executeQuery()) {
            ArrayList<Reserva> reservas = new ArrayList<>();
            while (rs.next()) {
                reservas.add(carregarReserva(rs));
            }
            return reservas;
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao consultar reservas: " + ex.getMessage(), ex);
        }
    }

    public Reserva read(int id) {
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(SELECT_RESERVAS + "WHERE r.id_reserva = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? carregarReserva(rs) : null;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao buscar reserva: " + ex.getMessage(), ex);
        }
    }

    public void update(Reserva reserva) {
        String sql = "UPDATE reserva SET data_reserva = ?, data_limite_pagamento = ?, "
                + "valor_reserva = ?, id_cliente = ?, pacote_id_pacote = ?, "
                + "pagamento_id_pagamento = ? WHERE id_reserva = ?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            preencherReserva(stmt, reserva);
            stmt.setInt(7, reserva.getIdReserva());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao atualizar reserva: " + ex.getMessage(), ex);
        }
    }

    public void destroy(Reserva reserva) {
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(
                        "DELETE FROM reserva WHERE id_reserva = ?")) {
            stmt.setInt(1, reserva.getIdReserva());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao excluir reserva: " + ex.getMessage(), ex);
        }
    }

    private void preencherReserva(PreparedStatement stmt, Reserva reserva) throws SQLException {
        stmt.setDate(1, reserva.getDataReserva() == null
                ? null : java.sql.Date.valueOf(reserva.getDataReserva()));
        stmt.setDate(2, reserva.getDataLimitePagamento() == null
                ? null : java.sql.Date.valueOf(reserva.getDataLimitePagamento()));
        stmt.setBigDecimal(3, reserva.getValorReserva());
        stmt.setInt(4, reserva.getCliente().getId());
        stmt.setInt(5, reserva.getPacote().getIdPacote());
        stmt.setInt(6, reserva.getPagamento().getIdPagamento());
    }

    private Reserva carregarReserva(ResultSet rs) throws SQLException {
        Reserva reserva = new Reserva();
        reserva.setIdReserva(rs.getInt("id_reserva"));
        java.sql.Date dataReserva = rs.getDate("data_reserva");
        java.sql.Date dataLimite = rs.getDate("data_limite_pagamento");
        reserva.setDataReserva(dataReserva == null ? null : dataReserva.toLocalDate());
        reserva.setDataLimitePagamento(dataLimite == null ? null : dataLimite.toLocalDate());
        reserva.setValorReserva(rs.getBigDecimal("valor_reserva"));

        Cliente cliente = new Cliente();
        cliente.setId(rs.getInt("id_cliente"));
        cliente.setCpf(rs.getString("cpf"));
        cliente.setTelefone(rs.getString("telefone"));
        cliente.setNome(rs.getString("cliente_nome"));
        java.sql.Date nascimento = rs.getDate("data_nasc");
        cliente.setDataNascimento(nascimento);
        reserva.setCliente(cliente);

        Pacote pacote = new Pacote();
        pacote.setIdPacote(rs.getInt("id_pacote"));
        pacote.setTitulo(rs.getString("titulo"));
        reserva.setPacote(pacote);

        Pagamento pagamento = new Pagamento();
        pagamento.setIdPagamento(rs.getInt("id_pagamento"));
        pagamento.setTipo(rs.getString("tipo"));
        pagamento.setJuros(rs.getBigDecimal("juros"));
        reserva.setPagamento(pagamento);
        return reserva;
    }
}
