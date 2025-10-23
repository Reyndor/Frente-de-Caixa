package Cadastro;

public class Produto {
    private final String idProduto;
    private String nome;
    private int estoque;

    public Produto(String idProduto, String nome, int estoque) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.estoque = estoque;
    }

    public String getIdProduto() {
        return idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public void adicionarEstoque(int quantidade) {
        this.estoque+=quantidade;
    }

    public String toString(){
        return "-ID: "+idproduto+" Nome: "+nome" Estoque: "+estoque);
    }
}