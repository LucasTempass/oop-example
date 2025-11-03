public class Main {

	public static void main(String[] args) {
		Livro livro1 = new Livro("1984", "George Orwell", "123-456-789");
		livro1.exibirInformacoes();
		System.out.println("-------------------------");
		Livro livro2 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "987-654-321");
		livro2.exibirInformacoes();

		Aluno aluno = new Aluno("Maria Silva", "A00001", "Engenharia");
		Professor professor = new Professor("João Souza", "P00001", "Física");

		Emprestimo emprestimo1 = new Emprestimo(livro1, aluno);
		Emprestimo emprestimo2 = new Emprestimo(livro2, professor);

		System.out.println("-------------------------");
		emprestimo1.exibirResumoEmprestimo();
		System.out.println("-------------------------");
		emprestimo2.devolverLivro();
		emprestimo2.exibirResumoEmprestimo();
	}

}
