package poo;

public class Aluno {
    
    String nome;
    int matricula;
    double[] notas = new double[3];
    
    double media;
    
    void calcularMedia(){
        double soma = 0;
        for (double nota : notas){
            soma += nota;
        }
        media = soma / 3;
    }
    
}
