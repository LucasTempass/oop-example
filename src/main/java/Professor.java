public class Professor extends Usuario {

	private final String departamento;

	protected Professor(String nome, String id, String departamento) {
		super(nome, id);
		this.departamento = departamento;
	}

	@Override
	public void exibirTipoUsuario() {
		System.out.println("Tipo de Usuário: Professor");
	}

	public String getDepartamento() {
		return departamento;
	}

}
