package relacaoClasses.atividadeComposicao;

public class Livro {
	private String titulo;
	private Autor autor;
	
	public Livro(String titulo, String autor) {
		this.titulo = titulo;
		this.autor = new Autor(autor);
	}
	public String getNome() {
		return titulo;
	}
	public void setNome(String titulo) {
		this.titulo = titulo;
	}
	public String getAutor() {
		return autor.getNome();
	}
}
