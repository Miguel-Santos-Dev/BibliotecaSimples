package entities;
import java.util.ArrayList;

public class Biblioteca {

    private final ArrayList<Livro> estante;

    public Biblioteca(){
        //Cria um ArrayList para adicionar os livros, como se fosse uma estante na biblioteca.
        this.estante = new ArrayList<>();
    }

    public void adicionarLivro(Livro novolivro){
        //Adiciona o objeto do novo Livro criado na estante da biblioteca.
        estante.add(novolivro);
    }

    public void listarLivros(){
        //Lista todos os livros da estante.
        System.out.println("\n--- Livros na entities.Biblioteca ---\n");

        for (Livro livro : estante){
            System.out.println("Título: " + livro.getTitulo() + " | Autor: " + livro.getAutor() + " Quantidade: " + livro.getQuantidade());
        }
    }
    public void emprestarLivro(String buscarTitulo){

        //Esse for é responsável por buscar o título a ser pego dentro da "estante" da biblioteca.
        for (Livro livro : estante){
            if (livro.getTitulo().equalsIgnoreCase(buscarTitulo)){

                //Se o livro estiver disponível, o programa irá diminuir 1 unidade do livro selecionado.
                if (livro.isDisponivel()){
                    livro.setQuantidade(livro.getQuantidade() - 1);
                    System.out.println("sucesso! Você pegou um livro: " + livro.getTitulo());
                } else if (livro.getQuantidade() == 0) {
                    livro.setDisponivel(false);
                    System.out.println("Humm... Parece que não temos este livro no momento.");
                }
            }
            return;
        }
        //Caso o for não encontre o livro.
        System.out.println("Livro não encontrado");
    }
}


