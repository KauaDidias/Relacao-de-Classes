package relacaoClasses.atividadeComposicao;

public class MainLivro {
	public static void main(String[] args) {
		Livro livro = new Livro ("Joça", "João");
		
		System.out.println("Livro: " + livro.getNome());
		System.out.println("Autor: " + livro.getAutor());
	}
}
