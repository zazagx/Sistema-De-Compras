import java.util.ArrayList;
import java.util.Scanner;

public class Aplicativo {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Produto> carrinho = new ArrayList<>();
    private String nome;
    private double preco;
    private int quantidade;






    public void start(){
        Carrinho carrinho1 = new Carrinho();


        System.out.println("--- Sistema de compras ---");

        while(true){
            System.out.println("Adicionar produto?");
            nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("s")){
                System.out.println("Qual nome do produto?");
                nome = scanner.nextLine();
                System.out.println("Preço: ");
                preco = scanner.nextDouble();
                scanner.nextLine();
                System.out.println("Quantidade: ");
                quantidade = scanner.nextInt();
                Produto produto = new Produto(nome,preco,quantidade);
                carrinho.add(produto);


            }







        }

    }


}
