package jvsr.clubedaleitura.modelo;

public class Usuario {
	int idUsuario;
	String login, senha;
	
	public Usuario() {
		super();
	}
	public int getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	@Override
	public String toString() {
		return String.format("Usuario [idUsuario=%s, login=%s, senha=%s]", idUsuario, login, senha);
	}
}
