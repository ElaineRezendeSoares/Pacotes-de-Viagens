package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.bean.Destino;
import model.bean.Pacote;

public class PacoteDAO {

    public void create(Pacote pacote) {
        String sql = "INSERT INTO pacote(duracao, roteiro, titulo, data_saida, data_chegada) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao()) {
            con.setAutoCommit(false);
            try (PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                preencherPacote(stmt, pacote);
                stmt.executeUpdate();
                try (ResultSet keys = stmt.getGeneratedKeys()) {
                    if (!keys.next()) {
                        throw new SQLException("O banco não retornou o ID do pacote criado.");
                    }
                    pacote.setIdPacote(keys.getInt(1));
                }
                salvarDestinos(con, pacote);
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao cadastrar pacote: " + ex.getMessage(), ex);
        }
    }

    public ArrayList<Pacote> read() {
        String sql = "SELECT p.id_pacote, p.duracao, p.roteiro, p.titulo, p.data_saida, "
                + "p.data_chegada, d.id_destino, d.nome, d.descricao "
                + "FROM pacote p LEFT JOIN destino_pacote dp ON dp.id_pacote = p.id_pacote "
                + "LEFT JOIN destino d ON d.id_destino = dp.id_destino "
                + "ORDER BY p.id_pacote";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            Map<Integer, Pacote> pacotes = new LinkedHashMap<>();
            while (rs.next()) {
                Pacote pacote = carregarPacote(rs, pacotes);
                int idDestino = rs.getInt("id_destino");
                if (!rs.wasNull()) {
                    Destino destino = new Destino();
                    destino.setIdDestino(idDestino);
                    destino.setNome(rs.getString("nome"));
                    destino.setDescricao(rs.getString("descricao"));
                    pacote.getDestinos().add(destino);
                }
            }
            return new ArrayList<>(pacotes.values());
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao consultar pacotes: " + ex.getMessage(), ex);
        }
    }

    public Pacote read(int id) {
        String sql = "SELECT p.id_pacote, p.duracao, p.roteiro, p.titulo, p.data_saida, "
                + "p.data_chegada, d.id_destino, d.nome, d.descricao "
                + "FROM pacote p LEFT JOIN destino_pacote dp ON dp.id_pacote = p.id_pacote "
                + "LEFT JOIN destino d ON d.id_destino = dp.id_destino "
                + "WHERE p.id_pacote = ? ORDER BY d.id_destino";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                Map<Integer, Pacote> pacotes = new LinkedHashMap<>();
                while (rs.next()) {
                    Pacote pacote = carregarPacote(rs, pacotes);
                    int idDestino = rs.getInt("id_destino");
                    if (!rs.wasNull()) {
                        Destino destino = new Destino();
                        destino.setIdDestino(idDestino);
                        destino.setNome(rs.getString("nome"));
                        destino.setDescricao(rs.getString("descricao"));
                        pacote.getDestinos().add(destino);
                    }
                }
                return pacotes.isEmpty() ? null : pacotes.values().iterator().next();
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao buscar pacote: " + ex.getMessage(), ex);
        }
    }

    public void update(Pacote pacote) {
        String sql = "UPDATE pacote SET duracao = ?, roteiro = ?, titulo = ?, "
                + "data_saida = ?, data_chegada = ? WHERE id_pacote = ?";
        try (Connection con = Conexao.getConexao()) {
            con.setAutoCommit(false);
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                preencherPacote(stmt, pacote);
                stmt.setInt(6, pacote.getIdPacote());
                stmt.executeUpdate();
                salvarDestinos(con, pacote);
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                con.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao atualizar pacote: " + ex.getMessage(), ex);
        }
    }

    public void destroy(Pacote pacote) {
        try (Connection con = Conexao.getConexao()) {
            con.setAutoCommit(false);
            try (PreparedStatement destinos = con.prepareStatement(
                    "DELETE FROM destino_pacote WHERE id_pacote = ?");
                    PreparedStatement pacoteStmt = con.prepareStatement(
                            "DELETE FROM pacote WHERE id_pacote = ?")) {
                destinos.setInt(1, pacote.getIdPacote());
                destinos.executeUpdate();
                pacoteStmt.setInt(1, pacote.getIdPacote());
                pacoteStmt.executeUpdate();
                con.commit();
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Falha ao excluir pacote: " + ex.getMessage(), ex);
        }
    }

    private void preencherPacote(PreparedStatement stmt, Pacote pacote) throws SQLException {
        stmt.setInt(1, pacote.getDuracao());
        stmt.setString(2, pacote.getRoteiro());
        stmt.setString(3, pacote.getTitulo());
        stmt.setDate(4, pacote.getDataSaida() == null ? null : java.sql.Date.valueOf(pacote.getDataSaida()));
        stmt.setDate(5, pacote.getDataChegada() == null ? null : java.sql.Date.valueOf(pacote.getDataChegada()));
    }

    private void salvarDestinos(Connection con, Pacote pacote) throws SQLException {
        try (PreparedStatement excluir = con.prepareStatement(
                "DELETE FROM destino_pacote WHERE id_pacote = ?");
                PreparedStatement inserir = con.prepareStatement(
                        "INSERT INTO destino_pacote(id_destino, id_pacote) VALUES (?, ?)")) {
            excluir.setInt(1, pacote.getIdPacote());
            excluir.executeUpdate();
            List<Destino> destinos = pacote.getDestinos();
            if (destinos == null) {
                return;
            }
            for (Destino destino : destinos) {
                inserir.setInt(1, destino.getIdDestino());
                inserir.setInt(2, pacote.getIdPacote());
                inserir.addBatch();
            }
            inserir.executeBatch();
        }
    }

    private Pacote carregarPacote(ResultSet rs, Map<Integer, Pacote> pacotes) throws SQLException {
        int id = rs.getInt("id_pacote");
        Pacote pacote = pacotes.get(id);
        if (pacote == null) {
            pacote = new Pacote();
            pacote.setIdPacote(id);
            pacote.setDuracao(rs.getInt("duracao"));
            pacote.setRoteiro(rs.getString("roteiro"));
            pacote.setTitulo(rs.getString("titulo"));
            java.sql.Date saida = rs.getDate("data_saida");
            java.sql.Date chegada = rs.getDate("data_chegada");
            pacote.setDataSaida(saida == null ? null : saida.toLocalDate());
            pacote.setDataChegada(chegada == null ? null : chegada.toLocalDate());
            pacotes.put(id, pacote);
        }
        return pacote;
    }
}
