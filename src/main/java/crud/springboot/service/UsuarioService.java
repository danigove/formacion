package crud.springboot.service;

import java.util.List;

import org.springframework.data.domain.Page;

import crud.springboot.model.Usuario;

public interface UsuarioService {
	List<Usuario> getAllUsers();
	void saveUser(Usuario user);
	Usuario getUserById(long id);
	void deleteUserById(long id);
	void registrarUsuario(Usuario usuario);
	Page<Usuario> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);
}
