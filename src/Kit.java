import java.util.ArrayList;
import java.util.List;

public class Kit implements ItemLoja{

    private final String nome;
    private  List<ItemLoja> itens=new ArrayList<>();

    public Kit(String nome) {
        this.nome = nome;
        this.itens= new ArrayList<>();
    }

    public void adicionarProduto(ItemLoja produto){
        itens.add(produto);
    }

    public void removerProduto(ItemLoja produto){
        itens.remove(produto);
    }

    @Override
    public String getNome() {
        return this.nome;
    }
    @Override
    public double getPreco() {
       double total=0.0;
       for(ItemLoja item:itens){
           total+=item.getPreco();
       }
       return total;
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println(prefixo + " -Kit " + getNome() + " " + getPreco());

        for  (ItemLoja item : itens){
            item.exibir(prefixo + " ");
        }

    }
}
