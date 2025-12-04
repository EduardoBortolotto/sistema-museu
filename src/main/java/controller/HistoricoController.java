/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import data.HistoricoDAO;
import model.ItemHistorico;
import java.util.List;
/**
 *
 * @author eduar
 */
public class HistoricoController {
    
    private HistoricoDAO historicoDAO;
    
    public HistoricoController() {
        this.historicoDAO = new HistoricoDAO();
    }
    
    public boolean cadastrarItem(String titulo, String tipo, int ano, String descricao) {
        
        ItemHistorico item = new ItemHistorico();
        item.setTitulo(titulo);
        item.setTipo(tipo);
        item.setAno(ano);
        item.setDescricao(descricao);
        
        return historicoDAO.inserir(item);
    }
    
    public List<ItemHistorico> listarItens() {
        return historicoDAO.listarTodos();
    }
    
    public boolean atualizarItem(int id, String titulo, String tipo, int ano, String descricao) {
        
        ItemHistorico item = new ItemHistorico();
        item.setId(id);
        item.setTitulo(titulo);
        item.setTipo(tipo);
        item.setAno(ano);
        item.setDescricao(descricao);
        
        return historicoDAO.atualizar(item);
    }
    
    public boolean excluirItem(int id) {
        return historicoDAO.excluir(id);
    }
    
}
