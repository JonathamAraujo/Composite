//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ItemLoja itemLoja = new Produto("Teclado",160.00) ;
        ItemLoja itemLoja2 = new Produto("Mouse",200.00) ;
        ItemLoja itemLoja3 = new Produto("Headset Gamer",300.00) ;
        ItemLoja itemLoja4 = new Produto("Monitor",600.00) ;

        Kit kit = new Kit("Perifericos");
        kit.adicionarProduto(itemLoja);
        kit.adicionarProduto(itemLoja2);
        kit.adicionarProduto(itemLoja3);

        Kit kit2 = new Kit("Setup");
        kit2.adicionarProduto(itemLoja4);
        kit2.adicionarProduto(kit);

        kit2.exibir(" ");


        }
    }
