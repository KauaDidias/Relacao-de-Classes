package relacaoClasses.composicao;

public class MainComposicao {
	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa("João", 80);	
		
		System.out.println(pessoa.getNome() + " Batidas de coração: " + pessoa.getCoracao());
	}
}
