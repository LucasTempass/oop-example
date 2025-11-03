import java.time.*;

public class Emprestimo {

	private final LocalDateTime dataEmprestimo;
	private final Livro livro;
	private final Usuario usuario;
	private LocalDateTime dataDevolucao;

	public Emprestimo(Livro livro, Usuario usuario) {
		assert livro.isDisponivel() : "Livro não disponível para empréstimo.";
		this.dataEmprestimo = LocalDateTime.now();
		this.livro = livro;
		this.usuario = usuario;
		livro.emprestar();
	}

	public void devolverLivro() {
		this.dataDevolucao = LocalDateTime.now();
		livro.devolver();
	}

	public void exibirResumoEmprestimo() {
		System.out.println("Resumo do Empréstimo:");
		System.out.println("Data do Empréstimo: " + dataEmprestimo);
		System.out.println("Livro: " + livro.getTitulo() + " por " + livro.getAutor());
		System.out.println("Usuário: " + usuario.getNome());
		usuario.exibirTipoUsuario();
		if (dataDevolucao == null) {
			System.out.println("Livro ainda não devolvido.");
		} else {
			System.out.println("Data da Devolução: " + dataDevolucao);
		}
	}

}
