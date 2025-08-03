package br.com.catalogo.repository;

import br.com.catalogo.model.Livro;
import br.com.catalogo.util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroRepository {

    public LivroRepository() {
        try (Connection conn = Conexao.getConnection()) {
            String sql = "CREATE TABLE IF NOT EXISTS livros (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "titulo TEXT, autor TEXT, ano TEXT, isbn TEXT, descricao TEXT)";
            conn.createStatement().execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void salvar(Livro livro) {
        try (Connection conn = Conexao.getConnection()) {
            String sql = "INSERT INTO livros (titulo, autor, ano, isbn, descricao) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setString(3, livro.getAno());
            ps.setString(4, livro.getIsbn());
            ps.setString(5, livro.getDescricao());
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Livro> listar() {
        List<Livro> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM livros");
            while (rs.next()) {
                lista.add(new Livro(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("ano"),
                        rs.getString("isbn"),
                        rs.getString("descricao")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Livro> buscarPorAutor(String autor) {
        return buscar("autor", autor);
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        return buscar("titulo", titulo);
    }

    private List<Livro> buscar(String campo, String valor) {
        List<Livro> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection()) {
            String sql = "SELECT * FROM livros WHERE " + campo + " LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + valor + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Livro(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("ano"),
                        rs.getString("isbn"),
                        rs.getString("descricao")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
