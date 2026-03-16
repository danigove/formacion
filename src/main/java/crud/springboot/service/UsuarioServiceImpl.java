package crud.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import crud.springboot.model.Usuario;
import crud.springboot.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

	@Autowired
	private UsuarioRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public List<Usuario> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public void saveUser(Usuario employee) {
		this.userRepository.save(employee);
	}

	@Override
	public Usuario getUserById(long id) {
		Optional<Usuario> optional = userRepository.findById(id);
		Usuario user = null;
		if (optional.isPresent()) {
			user = optional.get();
		} else {
			throw new RuntimeException(" Employee not found for id :: " + id);
		}
		return user;
	}

	@Override
	public void deleteUserById(long id) {
		this.userRepository.deleteById(id);
	}

	@Override
	public Page<Usuario> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection) {
		Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() :
			Sort.by(sortField).descending();
		
		Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort);
		return this.userRepository.findAll(pageable);
	}

	@Override
	public void registrarUsuario(Usuario usuario) {
		//usuario que hace la llamada es admin
		if(usuario.getPassword() != null){
			if(usuario.getPassword().equals(usuario.getClaveUsuarioConfirmar())){
				String encodedPassword = passwordEncoder.encode(usuario.getPassword());
				usuario.setPassword(encodedPassword);
		        userRepository.save(usuario);
			}
		} else {
//            model.addAttribute("error", "Usuario no encontrado");

		}
		
	}
}
