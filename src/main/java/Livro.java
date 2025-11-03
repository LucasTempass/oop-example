public class Livro {

	private final String titulo;
	private final String autor;
	private final String isbn;
	private boolean disponivel;

	public Livro(String titulo, String autor, String isbn) {
		this.titulo = titulo;
		this.autor = autor;
		this.isbn = isbn;
		this.disponivel = true;
	}

	public boolean emprestar() {
		if (disponivel) {
			disponivel = false;
			return true;
		} else {
			return false;
		}
	}

	public void devolver() {
		disponivel = true;
	}

	public void exibirInformacoes() {
		System.out.println("Título: " + titulo);
		System.out.println("Autor: " + autor);
		System.out.println("ISBN: " + isbn);
		System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
	}


	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public String getIsbn() {
		return isbn;
	}

	public boolean isDisponivel() {
		return disponivel;
	}

}
