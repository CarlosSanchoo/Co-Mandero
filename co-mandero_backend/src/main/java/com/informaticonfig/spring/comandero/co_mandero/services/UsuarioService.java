package com.informaticonfig.spring.comandero.co_mandero.services;
import com.informaticonfig.spring.comandero.co_mandero.models.Usuario;
import com.informaticonfig.spring.comandero.co_mandero.DTOs.UsuarioDTO;
import com.informaticonfig.spring.comandero.co_mandero.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;



@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario crearUsuario(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        return usuarioRepository.save(usuario);
    }
    
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

}
