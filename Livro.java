package poo;

public class Livro {
    
    String titulo;
    String autor;
    int anoPublicacao;
    boolean disponivel;
    
    void emprestar(){
        disponivel = false;
        System.out.println("O livro "+titulo+" foi pego emprestado.");
    }
    void devolver(){
        disponivel = true;
        System.out.println("O livro "+titulo+" foi devolvido.");
    }
}
