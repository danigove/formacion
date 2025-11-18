package crud.springboot.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class User {
	
	@Id
	@Column(name = "id_usuario")
	private int idUsuario;
	
	@Column(name = "nombre_usuario")
    private String userName;
	
	 @Column(name = "clave_usuario")
    private String claveUsuario;

	public User() {
		 
	 }
    public User(String userName, String claveUsuario) {
        this.userName = userName;
        this.claveUsuario = claveUsuario;
    }

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUsername() {
		return userName;
	}

	public void setUsername(String userName) {
		this.userName = userName;
	}

	public String getClaveUsuario() {
		return claveUsuario;
	}

	public void setClaveUsuario(String claveUsuario) {
		this.claveUsuario = claveUsuario;
	}


}
