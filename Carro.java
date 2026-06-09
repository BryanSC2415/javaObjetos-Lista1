package poo;

public class Carro {
    
    String marca;
    
    String modelo;
    
    int ano;
    
    boolean ligado;
    
    void ligar(){
        System.out.println("Ligou o carro.");
        ligado = true;
    }
    void desligar(){
        System.out.println("Desligou o carro.");
        ligado = false;
    }
}
