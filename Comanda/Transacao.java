protected class Transacao{
    private int idtransacao;
    private int idcomanda;
    private char tipo; //D - DIREITO (RECEBIMENTO)    O - OBRIGACAO   R - REEMBOLSOS
    private int valortransacao;
    private int dtatransacao;

    Transacao(int idtransacao,int idcomanda,int valortransacao,char tipo){
        this.idtransacao = idtransacao; //ou outro metodo de gerar ID
        this.idcomanda = idcomanda;
        this.valortransacao = valortransacao;
        this.dtatransacao = 1; //gerar data
        this.tipo = tipo;
    }

    Transacao(int idtransacao,int valortransacao,char tipo){
        this.idtransacao = idtransacao; //ou outro metodo de gerar ID
        this.valortransacao = valortransacao;
        this.dtatransacao = 1; //gerar data
        this.tipo = tipo;
    }
}