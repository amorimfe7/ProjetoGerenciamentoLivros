import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean sistemaAtivo = true;
        int opcaoUsuario;
        Scanner sc = new Scanner(System.in);

        GerenciadorLivros gLivros = new GerenciadorLivros();

        ArrayList<String> livros = new ArrayList<>();;

        do{
            System.out.println("\n----- MENU -----\n");
            System.out.println("[1] - Cadastrar usuário");
            System.out.println("[2] - Listar usuários");
            System.out.println("[3] - Editar usuários");
            System.out.println("[4] - Excluir usuários");
            System.out.println("[0] - Fechar Sistema");

            opcaoUsuario = sc.nextInt();

            switch (opcaoUsuario){
                case 1:
                    System.out.println("-- CADASTRAR LIVRO --\n");
                    gLivros.CadastrarLivro(sc);
                    break;
                case 2:
                    System.out.println("-- LIVROS CADASTRADOS --");
                    gLivros.ListarLivros();
                    break;
                case 3:
                    System.out.println("-- EDITAR/ATUALIZAR LIVROS CADASTRADOS --\n");

                    for(String livro : livros){
                        System.out.println(livro);
                    }
                    //colocar dentro metodo
                    System.out.println("Digite o nome do livro a editar: ");
                    String nomeLivro = sc.nextLine();

                    int index = livros.indexOf(nomeLivro); //index da entrada do usuario

                    if(livros.contains(nomeLivro)){
                        gLivros.EditarLivro(index,nomeLivro);
                    } else{
                        System.out.printf("O livro '%s' não está cadastrado no sistema!\n",nomeLivro);
                        System.out.println("Insira um nome de livro válido");
                    }
                    break;

                case 4:
                    System.out.println("-- DELETAR LIVROS CADASTRADOS --\n");

                    System.out.println("Selecione um livro para remover: ");
                    nomeLivro = sc.nextLine();

                    gLivros.ExcluirLivro(nomeLivro);

                    System.out.println("O livro '%s' foi excluído com sucesso!");
                    break;
                case 0:
                    System.out.println("Encerrando sistema");
                    try{
                        Thread.sleep(2000);
                    } catch (InterruptedException e){
                        System.out.println("Erro THREAD\n");
                        e.printStackTrace();
                    }
                    break;
            }

        } while(sistemaAtivo = true);

    }
}
