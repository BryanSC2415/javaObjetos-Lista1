package poo;

import java.util.Scanner;

public class Atividade07MAIN {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Produto pd = new Produto();
    
    System.out.println("Digite o nome do produto: ");
    pd.nome = sc.nextLine();
    
    System.out.println("Digite o preço do produto: ");
    pd.preco = sc.nextDouble();
    
    pd.qtd = 100;
    
    
    loop:
    while(true){
    System.out.println("Temos "+pd.qtd+" unidades de "+pd.nome+" em estoque.");
    System.out.println("1 - Vender");
    System.out.println("2 - Repor");
    System.out.println("3 - Sair");
    int escolha = sc.nextInt();
    switch (escolha){
        case 1:
            pd.vender();
            break;
        case 2:
            pd.reporEstoque();
            System.out.println("Reposição concluída.");
            break;
        case 3:
            break loop;
    }
    
}
}
}