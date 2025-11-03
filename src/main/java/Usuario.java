public abstract class Usuario {

	private final String nome;
	private final String id;

	protected Usuario(String nome, String id) {
		this.nome = nome;
		this.id = id;
	}

	public abstract void exibirTipoUsuario();

	public String getNome() {
		return nome;
	}

	public String getId() {
		return id;
	}

}
