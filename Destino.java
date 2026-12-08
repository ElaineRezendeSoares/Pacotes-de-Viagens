



package model.bean;





public class Destino {
    private int id;
    private String nome;
    private String descricao;
    
    

    public int getId() {
        return id;
    }

    public int getIdDestino() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdDestino(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return nome == null ? "" : nome;
    }
    
}
