/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

import java.util.Scanner;

/**
 *
 * @author Bryan
 */
public class Atividade02MAIN {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ContaBancaria cb = new ContaBancaria();
        
        cb.numeroConta = "1298";
        cb.saldo = 500.00;
        cb.titular = "Bryan Carvalho";
        
        System.out.println("Saldo atual: R$"+cb.saldo);
        System.out.println("1 - Realizar depósito");
        System.out.println("2 - Realizar saque");
        System.out.println("3 - Sair");
        int escolha = sc.nextInt();
        switch (escolha){
            case 1:
                cb.depositar();
                System.out.println("Depósito concluído. Saldo atual: R$"+cb.saldo);
                break;
            case 2:
                cb.sacar();
                if (cb.saldo > 0){
                System.out.println("Saque concluído. Saldo atual: R$"+cb.saldo);
                } else {
                    System.out.println("Saldo insuficiente.");
                }
                break;
            default:
                break;
                
                
                
        }
        
}
}
