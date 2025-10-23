public class Util{
 
    public double getValorTotal(ArrayList<ComandaItem> c){
        ArrayList<ComandaItem> itens = new ArrayList<>();
        ComandaItem item = new ComandaItem();

        double valortotal = 0.0;

        for(int i; i<c.size() ; ++i){
            item = c.get(i);
            itens.add(item) ;
            valortotal += item.precounitario * item.quantidade;
        }

        return valortotal;
    }

}