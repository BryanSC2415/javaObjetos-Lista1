package poo;

import java.util.Scanner;

public class Atividade05MAIN {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Livro lv = new Livro();
    
    System.out.println("Digite o título do livro: ");
    lv.titulo = sc.nextLine();
    
    System.out.println("Digite o nome do autor: ");
    lv.autor = sc.nextLine();
    
    System.out.println("Digite o ano de publicação do livro: ");
    lv.anoPublicacao = sc.nextInt();
    
    lv.disponivel = true;
    
    loop:
    while (true){
        System.out.println("1 - Pegar o livro emprestado");
        System.out.println("2 - Devolver o livro");
        System.out.println("3 - Verificar o estado do livro");
        System.out.println("4 - Sair");
        int escolha = sc.nextInt();
        switch (escolha){
            case 1:
                if(lv.disponivel == true){
                    lv.emprestar();
                } else {
                System.out.println("O livro não está disponível.");
                }
                break;
            case 2:
                if(lv.disponivel == false){
                    lv.devolver();
                }else {
                    System.out.println("O livro já foi devolvido.");
                }
                break;
            case 3:
                if (lv.disponivel == true){
                    System.out.println("O livro está disponível.");
                }else{
                    System.out.println("O livro está indisponível;");
                }
                break;
            case 4:
                System.out.println("Saindo...");
                break loop;
        }
    }
    
}
}
