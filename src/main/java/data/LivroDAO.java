/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import java.sql.Connection;
import java.sql.SQLException;
import model.Livro;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author eduar
 */
public class LivroDAO {
    
    private Conexao conexao;
    private Connection conn;
    
    public LivroDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public boolean inserir(Livro livro) {
        
        try {
            String sql = "INSERT INTO livros(titulo, autor, ano, editora, categoria) VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAno());
            stmt.setString(4, livro.getEditora());
            stmt.setString(5, livro.getCategoria());
            stmt.execute();
            return true;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir livros: "+ ex.getMessage());
            return false;
        }
    }
    
    public ArrayList<Livro> listarTodos() {
        
        String sql = "SELECT * FROM livros";
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            
            ResultSet rs = stmt.executeQuery();
            ArrayList<Livro> listaLivros = new ArrayList();
            
            while(rs.next()) {
                Livro l = new Livro();
                l.setId(rs.getInt("id"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor"));
                l.setAno(rs.getInt("ano"));
                l.setEditora(rs.getString("editora"));
                l.setCategoria(rs.getString("categoria"));
                listaLivros.add(l);
            }
            return listaLivros;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao listar livros: "+ ex.getMessage());
            return null;
        }    
    }
    
    
    public boolean atualizar(Livro livro) {
        
        try {
            String sql = "UPDATE livros SET titulo=?, autor=?, ano=?, editora=?, categoria=? WHERE id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAno());
            stmt.setString(4, livro.getEditora());
            stmt.setString(5, livro.getCategoria());
            stmt.setInt(6, livro.getId());
            stmt.execute();
            return true;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar livros: "+ ex.getMessage());
            return false;
        }
    }
    
    public boolean excluir(int id) {
        
        try {
            String sql = "DELETE FROM livros WHERE id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            return true;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao excluir livros: "+ ex.getMessage());
            return false;
        }
    }
    
}
