package poo;

import java.util.Scanner;

public class Atividade04MAIN {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Funcionario fn = new Funcionario();
    
    System.out.println("Digite seu nome: ");
    fn.nome = sc.nextLine();
    
    System.out.println("Digite seu departamento: ");
    fn.departamento = sc.nextLine();
    
    System.out.println("Digite seu salário atual: ");
    fn.salario = sc.nextDouble();
    
    fn.aumentarSalario();
    
}
}    
    
    
