/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import java.sql.Connection;
import java.sql.SQLException;
import model.ItemHistorico;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author eduar
 */
public class HistoricoDAO {
    
    private Conexao conexao;
    private Connection conn;
    
    public HistoricoDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public boolean inserir(ItemHistorico historico) {
        
        try {
            String sql = "INSERT INTO historico(titulo, tipo, ano, descricao) VALUES (?, ?, ?, ?)";
            
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, historico.getTitulo());
            stmt.setString(2, historico.getTipo());
            stmt.setInt(3, historico.getAno());
            stmt.setString(4, historico.getDescricao());
            stmt.execute();
            return true;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir itens historicos: "+ ex.getMessage());
            return false;
        }
    }
    
    public ArrayList<ItemHistorico> listarTodos() {
        
        String sql = "SELECT * FROM historico";
        
        try {
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            
            ResultSet rs = stmt.executeQuery();
            ArrayList<ItemHistorico> listaItemHistorico = new ArrayList();
            
            while(rs.next()) {
                ItemHistorico ih = new ItemHistorico();
                ih.setId(rs.getInt("id"));
                ih.setTitulo(rs.getString("titulo"));
                ih.setTipo(rs.getString("tipo"));
                ih.setAno(rs.getInt("ano"));
                ih.setDescricao(rs.getString("descricao"));
                listaItemHistorico.add(ih);
            }
            return listaItemHistorico;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao listar itens historicos: "+ ex.getMessage());
            return null;
        }
    }
    
    public boolean atualizar(ItemHistorico historico) {
        
        try {
            String sql = "UPDATE historico SET titulo=?, tipo=?, ano=?, descricao=? WHERE id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, historico.getTitulo());
            stmt.setString(2, historico.getTipo());
            stmt.setInt(3, historico.getAno());
            stmt.setString(4, historico.getDescricao());
            stmt.setInt(5, historico.getId());
            stmt.execute();
            return true;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar itens historicos: "+ ex.getMessage());
            return false;
        }
    }
    
    public boolean excluir(int id) {
        
        try {
            String sql = "DELETE FROM historico WHERE id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            return true;
            
        } catch (SQLException ex) {
            System.out.println("Erro ao excluir itens historicos: "+ ex.getMessage());
            return false;
        }
    }
    
}
