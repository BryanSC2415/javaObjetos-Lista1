package poo;

import java.util.Scanner;

public class Atividade06MAIN {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno al = new Aluno();
        System.out.println("Digite seu nome: ");
        al.nome = sc.nextLine();
        
        System.out.println("Digite sua matrícula: ");
        al.matricula = sc.nextInt();
        
        System.out.println("Digite sua primeira nota: ");
        al.notas[0] = sc.nextDouble();
        
        System.out.println("Digite sua segunda nota: ");
        al.notas[1] = sc.nextDouble();
        
        System.out.println("Digite sua terceira nota: ");
        al.notas[2] = sc.nextDouble();
        
        al.calcularMedia();
        if (al.media >= 6){
            System.out.println("Você foi aprovado com uma média de "+al.media+" pontos.");
        } else {
            System.out.println("Você reprovou. Média de pontos: "+al.media);
        }
        
        
    }
        
    }

