package crud.springboot.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
	
	@Id
	@Column(name = "id_usuario")
	private int idUsuario;
	
	@Column(name = "nombre_usuario")
    private String username;
	
	private String claveUsuarioConfirmar;
	
	 @Column(name = "clave_usuario")
    private String password;
	 
	 @Column(name = "email_usuario")
	 private String email;

	 
	 @Column(name = "tipo_usuario")
	 private boolean tipoUsuario;

	public Usuario() {
		 
	 }
    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getClaveUsuarioConfirmar() {
		return claveUsuarioConfirmar;
	}
	public void setClaveUsuarioConfirmar(String claveUsuarioConfirmar) {
		this.claveUsuarioConfirmar = claveUsuarioConfirmar;
	}
	public boolean getTipoUsuario() {
		return tipoUsuario;
	}
	public void setTipoUsuario(boolean tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}


}
