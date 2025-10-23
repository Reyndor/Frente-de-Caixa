package Operacao;

public class Caixa{
    private int idcaixa;
    private double balancoAtual;

    public Caixa(int idcaixa){
        this.idcaixa = idcaixa;
        this.balancoAtual = 0.0;
    }

    public updateBalanco(double v){
        this.balancoAtual = v;
    }

    public int geraComanda(){
        Comanda.geraComanda(this.seqcaixa);
    }

    public void addItem(int seqcomanda, int seqproduto, int quantidade, double precounitario){
        Comanda.addItem(seqcomanda, seqproduto, quantidade, precounitario);
    }
        
    public void finalizaComanda(){
        Comanda.finalizaComanda();

        System.out.println("Compra finalizada. Novo balanco: R$"+balancoAtual);
    }

    public processaPagamento(double valortotal){
        this.balancoAtual += valortotal; 
    }

    processaReembolso(double valor, int idcomanda){
        Transacao.geraTransacao(this.idcaixa, idcomanda, valortotal,'R');
    }

    geraRelatorioDia(){

    }
}