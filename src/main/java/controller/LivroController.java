/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import data.LivroDAO;
import model.Livro;
import java.util.List;

/**
 *
 * @author eduar
 */
public class LivroController {
    
    private LivroDAO livroDAO;
    
    public LivroController() {
        this.livroDAO = new LivroDAO();
    }
    
    //Cadastrar novo livro
    public boolean cadastrarLivro(String titulo, String autor, int ano, String editora, String categoria) {
        
        Livro livro = new Livro();
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setAno(ano);
        livro.setEditora(editora);
        livro.setCategoria(categoria);
        
        return livroDAO.inserir(livro);
    }
    
    public List<Livro> listarLivros() {
        return livroDAO.listarTodos();
    }
    
    public boolean atualizarLivro(int id, String titulo, String autor, int ano, String editora, String categoria) {
        
        Livro livro = new Livro();
        livro.setId(id);
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setAno(ano);
        livro.setEditora(editora);
        livro.setCategoria(categoria);
        
        return livroDAO.atualizar(livro);
    }
    
    public boolean excluirLivro(int id) {
        return livroDAO.excluir(id);    
    }
    
}
