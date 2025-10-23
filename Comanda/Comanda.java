import java.util.ArrayList;

public class Comanda{
    private int idcomanda;
    private int idcaixa;
    private ArrayList<ComandaItem> itens = new ArrayList<>();

    private geraIDComanda(int idcaixa){
        //implementar
    }

    public int geraComanda(int idcaixa){
        this.idcaixa = idcaixa; 
        this.idcomanda = geraIDComanda(idcaixa);
        
        return idcomanda;
    }

    public Comanda getComanda(ArrayList<Comanda> c, int idcomanda){
        Comanda tempcomanda = new Comanda();

        for (i=0 ; i<c.size(); ++i){
            tempcomanda = c.get[i];
            if(tempcomanda.idcomanda == idcomanda)
                return tempcomanda;
        }
        System.out.println("Comanda nao encontrada");
        return null;
    }


    public void addItem(int seqproduto, int quantidade, int precounitario){
        //checa estoque
        double estoque = Produto.getEstoque(ArrayListseqproduto);

        if (estoque >= quantidade){
            ComandaItem item = new ComandaItem(this.idcomanda, seqproduto, quantidade, precounitario);
            itens.add(item);
        }
        else{
            //exception
        }
    }

    public string finalizaComanda(){
        double valortotal = getValorTotal(itens);
        Transacao.geraTransacao(this.idcaixa, this.idcomanda, valortotal,'D');
        Caixa.processaPagamento(valorTotal);
    }

}