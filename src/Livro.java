public class Livro {

    private final String titulo;
    private final String autor;
    private int quantidade;
    private Boolean disponivel;

    //Construtor da classe Livro
    public Livro(String titulo, String autor, int quantidade) {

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
