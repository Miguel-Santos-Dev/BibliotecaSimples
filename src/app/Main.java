package app;

import entities.Biblioteca;
import entities.Livro;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Neste projeto, estou tentando faze-lo manualmente, sem copiar e colar da internet, testando meus conhecimentos de Java e POO.

            //Construtores
            Biblioteca biblioteca = new Biblioteca();
            Scanner scanner = new Scanner(System.in);

            //Variáveis locais
            int opcao = 0;
            String titulo;
            String autor;
            int quantidade;

            while (opcao != 4){
                //Loop do Menu do usuário. Irá ficar na tela até que o usuário digite uma opção válida;
                System.out.println("Deseja dicionar um livro? \n 1 - Sim \n 2 - Listar livros \n 3 - Pegar Livro \n 4 - Não");
                opcao = scanner.nextInt();
                scanner.nextLine();

                if (opcao == 1){
                //Menu do usuário.
                    while (true) {
                        System.out.println("Adicione o título:");
                        titulo = scanner.nextLine();
                        if (!titulo.isBlank()) {
                            break;
                        }
                        System.out.println("O título não pode ser vazio!");
                    }
                    while (true) {
                        System.out.println("Adicione o autor:");
                        autor = scanner.nextLine();
                        if (!autor.isBlank()) {
                            break;
                        }
                        System.out.println("O autor não pode ser vazio!");
                    }
                    while (true) {
                        System.out.println("Adicione a quantidade:");
                        //Verifica se o usuário digitou um número inteiro válido
                        if (scanner.hasNextInt()) {
                            quantidade = scanner.nextInt();
                            scanner.nextLine();
                            if (quantidade > 0) {
                                break;
                            }
                            System.out.println("A quantidade não pode ser 0 ou negativa!");
                        } else {
                            System.out.println("Digite um número válido!");
                            scanner.nextLine();
                        }
                    }
                System.out.println("Livro adicionado");
                System.out.println();

                try {
                    //Esse código faz com que o programa congele por 1 segundo (1000ms) após a menssagem de "Livro adicionado".
                    Thread.sleep(1000);
                }
                catch (InterruptedException e){
                    System.out.println("Ocorreu um erro, tente novamente");
                }
                //Nessa parte o programa cria um objeto do tipo livro com os dados inseridos pelo usuário e armazena na biblioteca.
                Livro novoLivro = new Livro(titulo, autor, quantidade);
                biblioteca.adicionarLivro(novoLivro);

            } else if (opcao == 2) {
                //Caso o usuário digite 2, será exibido a lista de livros da biblioteca, armazenada durante a execução do programa.
                biblioteca.listarLivros();
                try {
                    Thread.sleep(1500);
                }
                catch (InterruptedException e){
                    System.out.println("Ocorreu um erro, tente novamente.");
                }
                System.out.println();

            }   else if (opcao == 3) {
                //Nessa parte do código, o usuário pode pegar emprestado um livro
                System.out.println("Digite o título do livro que deseja pegar:");
                String tituloParaEmprestar = scanner.nextLine();
                biblioteca.emprestarLivro(tituloParaEmprestar);
                try {
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    System.out.println("Ocorreu um erro ao emprestar o livro.");
                }

            } else if (opcao == 4) {
                //Para a execução do programa
                System.out.println("Saindo do sistema...");
            }
            else {
                System.out.println("Opção invalida.");
            }
    }
            scanner.close();
  }
}
