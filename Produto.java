package poo;

import java.util.Scanner;


public class Produto {
    
    Scanner sc = new Scanner(System.in);
    
    String nome;
    double preco;
    int qtd;
    
    void vender(){
        System.out.println("Quantos(as) "+nome+" deseja vender?");
        int qtdvenda = sc.nextInt();
        if (qtdvenda > qtd){
            System.out.println("Quantidade indisponível.");
        } else{
            qtd -= qtdvenda;
            System.out.println("Venda concluída.");
        }
        
    }
    void reporEstoque(){
        System.out.println("Quantos(as) "+nome+" deseja repor?");
        qtd += sc.nextInt();
    }
    
}
