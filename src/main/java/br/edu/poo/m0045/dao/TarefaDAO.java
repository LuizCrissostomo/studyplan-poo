package br.edu.poo.m0045.dao;

import br.edu.poo.m0045.model.StatusTarefa;
import br.edu.poo.m0045.model.Tarefa;
import br.edu.poo.m0045.util.ConexaoDB;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TarefaDAO {

    private static final String COLUNAS =
            "id, titulo, descricao, prazo, status, disciplina_id";

    public void inserir(Tarefa t) throws SQLException {
        String sql = "INSERT INTO tarefa (titulo, descricao, prazo, status, disciplina_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, t.getTitulo());
            ps.setString(2, t.getDescricao());
            ps.setDate(3, Date.valueOf(t.getPrazo()));
            ps.setString(4, t.getStatus().name());
            ps.setInt(5, t.getDisciplinaId());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    t.setId(rs.getInt(1));
                }
            }
        }
    }

    public List<Tarefa> listar() throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM tarefa ORDER BY prazo";
        List<Tarefa> lista = new ArrayList<>();

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }

    public List<Tarefa> listarPorDisciplina(int disciplinaId) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM tarefa WHERE disciplina_id = ? ORDER BY prazo";
        List<Tarefa> lista = new ArrayList<>();

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, disciplinaId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montar(rs));
                }
            }
        }
        return lista;
    }

    public Optional<Tarefa> buscarPorId(int id) throws SQLException {
        String sql = "SELECT " + COLUNAS + " FROM tarefa WHERE id = ?";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(montar(rs));
                }
            }
        }
        return Optional.empty();
    }

    public boolean atualizar(Tarefa t) throws SQLException {
        String sql = "UPDATE tarefa SET titulo = ?, descricao = ?, prazo = ?, "
                + "status = ?, disciplina_id = ? WHERE id = ?";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getTitulo());
            ps.setString(2, t.getDescricao());
            ps.setDate(3, Date.valueOf(t.getPrazo()));
            ps.setString(4, t.getStatus().name());
            ps.setInt(5, t.getDisciplinaId());
            ps.setInt(6, t.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM tarefa WHERE id = ?";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Tarefa montar(ResultSet rs) throws SQLException {
        return new Tarefa(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("descricao"),
                rs.getDate("prazo").toLocalDate(),
                StatusTarefa.valueOf(rs.getString("status")),
                rs.getInt("disciplina_id")
        );
    }
}