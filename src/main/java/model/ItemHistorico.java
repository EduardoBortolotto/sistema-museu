/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author eduar
 */
public class ItemHistorico extends ItemAcervo {
    private String tipo;
    private String descricao;

    public ItemHistorico(String tipo, String descricao) {
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public ItemHistorico() {
        
    }
    
    public ItemHistorico(String tipo, String descricao, int id, String titulo, int ano) {
        super(id, titulo, ano);
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
}
