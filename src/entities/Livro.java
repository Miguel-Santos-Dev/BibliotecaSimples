package entities;

public class Livro {

    private final String titulo;
    private final String autor;
    private int quantidade;
    private Boolean disponivel;

    //Construtor da classe Livro
    public Livro(String titulo, String autor, int quantidade) {
        //Try catch de segurança, caso o usuário consiga digitar um valor nulo, o programa irá encerrar.
        if (titulo == null || titulo.isBlank() || autor == null || autor.isBlank() || quantidade <= 0){
            throw new IllegalArgumentException("Os campos não podem ser nulos");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.quantidade = quantidade;
        this.disponivel = true;
    }

    //Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Boolean isDisponivel() {
        if (quantidade <= 0) {
            disponivel = false;
        }
        return disponivel;
    }

    public int getQuantidade() {
        return quantidade;
    }

    //Setters
    public void setDisponivel(boolean status) {
        this.disponivel = status;
    }

    public void setQuantidade(int totalDeLivro){
        this.quantidade = totalDeLivro;
    }
    //Como o título do livro e o nome do autor são constantes, não tem motivo para haver um "set" para eles.
}
