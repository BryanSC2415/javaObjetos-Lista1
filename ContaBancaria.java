/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo;

import java.util.Scanner;

public class ContaBancaria {
    Scanner sc = new Scanner(System.in);
    
    String numeroConta;
    
    double saldo;
    
    String titular;
    
    void depositar(){
        System.out.println("Digite a quantia que deseja depositar: ");
        double deposito = sc.nextDouble();
        saldo += deposito;
    }
    
    void sacar(){
        System.out.println("Digite o valor que deseja sacar: ");
        double saque = sc.nextDouble();
        saldo -= saque;
    }
    
}
