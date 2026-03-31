import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorLivros {
    ArrayList<String> listaLivros = new ArrayList<>();

    String nomeLivro;

    public void CadastrarLivro(Scanner sc){
        try{

            System.out.println("Insira o nome do livro a ser cadastrado: ");
            nomeLivro = sc.next();
            listaLivros.add(nomeLivro);
            System.out.printf("O livro '%s' foi cadastrado com sucesso!", nomeLivro);

        } catch (Exception e){
            System.out.println("\nErro ao cadastrar livro");
        }
    }

    public void ListarLivros(){
        try{
            for(String livro : listaLivros){
                System.out.println("Nome do Livro: " + livro);
            }
        } catch (Exception e){
            System.out.println("\nErro ao listar livros");
        }
    }

    public void EditarLivro(int index, String nomeLivroNovo){
        try{
            listaLivros.set(index, nomeLivroNovo);
            //faz contains se a entrada do usuario tem na listaLivros,
            // pega index da entrada, e passa pelo metodo
        }catch (Exception e){
            System.out.println("\nErro ao editar livros");
        }
    }

    public void ExcluirLivro(String nomeLivro){
        try{
            listaLivros.remove(nomeLivro);

        } catch (Exception e){
            System.out.println("\nErro ao editar livros");
        }
    }


}
