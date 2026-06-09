package poo;

import java.util.Locale;
import java.util.Scanner;

public class Atividade01MAIN {

    public static void main(String[] args) {
        
        Locale localBrasil = Locale.of("pt","BR");
        
        Scanner sc = new Scanner(System.in);
        Pessoa p1 = new Pessoa();
        
        System.out.println("Digite o nome: ");
        p1.nome = sc.nextLine();
        
        System.out.println("Digite a idade: ");
        p1.idade = sc.nextInt();
        
        System.out.println("Digite a altura: ");
        p1.altura = sc.nextDouble();
        
        p1.apresentar();
        
        
    }
    
}
