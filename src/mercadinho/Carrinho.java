package mercadinho;

import java.util.ArrayList;

public class Carrinho{
    
    //bebidas
    private static final double VINHO = 50.00;
    private static final double CERVEJA = 5.90;
    private static final double REFRI = 3.99;
    private static final double SUCO = 2.70;
    
    //carnes
    private static final double LINGUICA = 10.00;
    private static final double BACON = 13.99;
    private static final double SALMAO = 60.00;
    private static final double FRANGO = 11.50;
    
    //frios
    private static final double BRIE = 90.00;
    private static final double GOUDA = 88.00;
    private static final double PROVOLONE = 60.00;
    private static final double GORGONZOLA = 30.50;
    
    //hortifruti
    private static final double ABACAXI = 7.99;
    private static final double UVA = 10.90;
    private static final double MORANGO = 15.00;
    private static final double TOMATE = 1.40;
    private static final double CENOURA = 1.50;
    
    //padaria
    private static final double PAO = 7.98;
    private static final double PRETZEL = 10.50;
    private static final double MACARON = 7.50;
    private static final double CROISSANT = 3.50;
    
    //private double soma = 0.0; //soma dos produtos
     //cria um array com todos os itens adicionados em cada tela específica por strings
    private ArrayList<String> listaCompras = new ArrayList<>();
    
    public Carrinho(){}
    
    
    //método que é chamado ao clicar em um produto
    public void adicionarCarrinho(String produto){
//        if(produto.equals("vinho")){ NÃO pode usar ==
//            soma += VINHO;
//            listaCompras.append("Vinho - R$50,00<br>");
//        }

        switch (produto) {
            //pega a string que foi passada e adiciona no array
            case "vinho" -> listaCompras.add("Vinho - R$50,00");
            case "cerveja" -> listaCompras.add("Cerveja - R$5,90");
            case "refri" -> listaCompras.add("Refri - R$3,99");
            case "suco" -> listaCompras.add("Suco - R$2,70");
            case "linguica" -> listaCompras.add("Linguiça - R$10,00");
            case "bacon" -> listaCompras.add("Bacon - R$13,99");
            case "salmao" -> listaCompras.add("Salmão - R$60,00");
            case "frango" -> listaCompras.add("Frango - R$11,50");
            case "gouda" -> listaCompras.add("Queijo Gouda rodela 1Kg - R$88,00");
            case "brie" -> listaCompras.add("Queijo Brie rodela 1Kg - R$90,00");
            case "provolone" -> listaCompras.add("Queijo Provolone rodela 1Kg - R$60,00");
            case "gorgonzola" -> listaCompras.add("Queijo Gorgonzola fatia 200g - R$30,50");
            case "abacaxi" -> listaCompras.add("Abacaxi - R$7,99");
            case "uva" -> listaCompras.add("Caixa de uvas - R$10,90");
            case "morango" -> listaCompras.add("Caixa de morangos - R$15,00");
            case "tomate" -> listaCompras.add("Tomate (unidade) - R$1,40");
            case "cenoura" -> listaCompras.add("Cenoura (unidade) - R$1,50");
            case "pao" -> listaCompras.add("Pacote de pão de forma - R$7,98");
            case "pretzel" -> listaCompras.add("Pretzel (unidade) - R$10,50");
            case "macaron" -> listaCompras.add("Macaron (unidade) - R$7,50");
            case "croissant" -> listaCompras.add("Croissant (unidade) - R$3,50");
            default -> {}
        }
        
        //System.out.println(soma);
    }
    
    //remove o item passado como parâmetro
    public void removerCarrinho(String item){
        listaCompras.remove(item);
    }
    
    //esvazia o array
    public void esvaziarCarrinho(){
        listaCompras.clear();
    }
    
    public double getTotal() {
        //zera o total toda vez que o métodos é chamado, para que o total possa ser recalculado
        double total = 0.0;
                
        //caso certa string seja encontrada no array, adiciona o preço relativo à ela
        for(String item : listaCompras){
            if(item.contains("Vinho")){
                total += VINHO;
            }else if(item.contains("Cerveja")){
                total += CERVEJA;
            }else if(item.contains("Refri")){
                total += REFRI;
            }else if(item.contains("Suco")){
                total += SUCO;
            }else if(item.contains("Linguiça")){
                total += LINGUICA;
            }else if(item.contains("Bacon")){
                total += BACON;
            }else if(item.contains("Salmão")){
                total += SALMAO;
            }else if(item.contains("Frango")){
                total += FRANGO;
            }else if(item.contains("Abacaxi")){
                total += ABACAXI;
            }else if(item.contains("uvas")){
                total += UVA;
            }else if(item.contains("morangos")){
                total += MORANGO;
            }else if(item.contains("Tomate")){
                total += TOMATE;
            }else if(item.contains("Cenoura")){
                total += CENOURA;
            }else if(item.contains("pão")){
                total += PAO;
            }else if(item.contains("Pretzel")){
                total += PRETZEL;
            }else if(item.contains("Macaron")){
                total += MACARON;
            }else if(item.contains("Croissant")){
                total += CROISSANT;
            }else if(item.contains("Brie")){
                total += BRIE;
            }else if(item.contains("Gouda")){
                total += GOUDA;
            }else if(item.contains("Provolone")){
                total += PROVOLONE;
            }else if(item.contains("Gorgonzola")){
                total += GORGONZOLA;
            }
        }
        
        return total;
    }
    
    //retorna a lista de strings
    public ArrayList<String> getLista(){
        return listaCompras;
    }

}
