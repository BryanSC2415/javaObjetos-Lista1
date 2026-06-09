package poo;

public class Funcionario {
    
    String nome;
    double salario;
    String departamento;
    
    void aumentarSalario(){
        salario = salario * 1.10;
        System.out.println("Parabéns pelo aumento, o seu salário agora é: R$ "+salario);
    }
    
}
