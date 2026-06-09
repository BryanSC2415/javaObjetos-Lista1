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
public class Atividade03MAIN {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Carro cr = new Carro();
        
        System.out.println("Qual a marca do seu carro?");
        cr.marca = sc.nextLine();
        
        System.out.println("Qual o modelo do seu carro?");
        cr.modelo = sc.nextLine();
        
        System.out.println("Qual o ano do seu carro?");
        cr.ano = sc.nextInt();
        
        loop:      
        while (true){
        System.out.println("1 - Ligar o carro");
        System.out.println("2 - Desligar o carro");
        System.out.println("3 - Verificar o estado do carro");
        System.out.println("4 - Sair");
        int escolha = sc.nextInt();
        switch (escolha){
            case 1:
                cr.ligar();
                break;
            case 2:
                cr.desligar();
                break;
            case 3:
                if (cr.ligado == true){
                    System.out.println("O "+cr.marca+" está ligado.");
                } else {
                    System.out.println("O "+cr.marca+" está desligado.");
                }
                break;
            case 4:
                System.out.println("Saindo...");
                break loop;
        
        }
        }        
        
        
}
}
