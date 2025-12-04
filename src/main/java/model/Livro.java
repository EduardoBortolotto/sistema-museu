/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author eduar
 */
public class Livro extends ItemAcervo {
    private String autor;
    private String editora;
    private String categoria;
    
    public Livro() {
        
    }

    public Livro(String autor, String editora, String categoria) {
        this.autor = autor;
        this.editora = editora;
        this.categoria = categoria;
    }

    public Livro(String autor, String editora, String categoria, int id, String titulo, int ano) {
        super(id, titulo, ano);
        this.autor = autor;
        this.editora = editora;
        this.categoria = categoria;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditora() {
        return editora;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
}
