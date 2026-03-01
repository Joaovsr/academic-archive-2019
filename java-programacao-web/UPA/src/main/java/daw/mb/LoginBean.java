package daw.mb;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import daw.dao.UsuarioDAO;
import daw.modelo.Usuario;

@SessionScoped
@ManagedBean
public class LoginBean {
	private Usuario usuario = new Usuario();
	
	public String efetuaLogin() {
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		boolean existe = usuarioDAO.existe(usuario);
		
		if(existe)
			return "medico?faces-redirect=true";
		else {
			usuario = new Usuario();
			return "login?faces-redirect=true";
		}
	}
	
	public boolean isLogado() {
		return usuario.getLogin() != null;
	}
	
	public String logout() {
		usuario = new Usuario();
		return "login?faces-redirect=true";
	}
	
	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	

}
