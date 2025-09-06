package listaprodutos;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Scanner;
/**
 * @author vihhs
 */
public class ListaProdutos {

    public static void main(String[] args) {
        List <String> produtos = new ArrayList<>();
        Scanner scann = new Scanner (System.in);
        
        System.out.println("Digite 'Fim' para encerrar");
        System.out.println("Digite 'Remover' para deletar algum item");
        
        while (true){
            String entrada = scann.nextLine();
            if (entrada.equalsIgnoreCase("Fim")){
                break;
            }else if (entrada.equalsIgnoreCase("Remover")){
                System.out.println("Digite o produto a ser removido: ");
                String produtosRemover = scann.nextLine();
                if (produtos.contains(produtosRemover)){
                   produtos.remove(produtosRemover);
                    System.out.println(produtosRemover+"removido da lista");
                }else{
                    System.out.println(produtosRemover+"Produto nao encontrado");
                }
            }else{
                produtos.add(entrada);
            }
        }scann.close();
        System.out.println("Lista não ordenada"+produtos);
        Collections.sorts(produtos);
        System.out.println("");
    }
    
}
