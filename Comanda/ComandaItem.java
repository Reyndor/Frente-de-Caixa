
public class ComandaItem{
    private int idcomanda;
    private int idproduto;
    private int quantidade;
    private double precounitario;

    public ComandaItem(int idcomanda, int idproduto, int quantidade, double precounitario){
        this.idcomanda = idcomanda;
        this.idproduto = idproduto;
        this.quantidade = quantidade;
        this.precounitario = precounitario;
    }
}