package br.edu.poo.m0045.dao;

import br.edu.poo.m0045.model.Disciplina;
import br.edu.poo.m0045.util.ConexaoDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DisciplinaDAO {

    
    public void inserir(Disciplina d) throws SQLException {
        String sql = "INSERT INTO disciplina (nome, professor, semestre) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, d.getNome());
            ps.setString(2, d.getProfessor());
            ps.setString(3, d.getSemestre());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    d.setId(rs.getInt(1));
                }
            }
        }
    }

    
    public List<Disciplina> listar() throws SQLException {
        String sql = "SELECT id, nome, professor, semestre FROM disciplina ORDER BY nome";
        List<Disciplina> lista = new ArrayList<>();

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(montar(rs));
            }
        }
        return lista;
    }

    
    public Optional<Disciplina> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, professor, semestre FROM disciplina WHERE id = ?";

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

    
    public boolean atualizar(Disciplina d) throws SQLException {
        String sql = "UPDATE disciplina SET nome = ?, professor = ?, semestre = ? WHERE id = ?";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getNome());
            ps.setString(2, d.getProfessor());
            ps.setString(3, d.getSemestre());
            ps.setInt(4, d.getId());

            return ps.executeUpdate() > 0;
        }
    }

    
    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM disciplina WHERE id = ?";

        try (Connection conn = ConexaoDB.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    
    private Disciplina montar(ResultSet rs) throws SQLException {
        return new Disciplina(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("professor"),
                rs.getString("semestre")
        );
    }
}