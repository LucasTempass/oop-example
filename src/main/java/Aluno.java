public class Aluno extends Usuario {

	private final String curso;

	protected Aluno(String nome, String id, String curso) {
		super(nome, id);
		this.curso = curso;
	}

	@Override
	public void exibirTipoUsuario() {
		System.out.println("Tipo de Usuário: Aluno");
	}

	public String getCurso() {
		return curso;
	}

}
