package crud.springboot.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import crud.springboot.repository.UsuarioRepository;

import org.springframework.security.core.userdetails.User;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username) 
            throws UsernameNotFoundException {

    	Usuario usuario = repo.findByUsername(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }

        return  User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.getTipoUsuario() ? "ADMIN" : "ALUMNO")
                .build();
    }
}
