package com.duoc.biblioteca.service;

import com.duoc.biblioteca.model.Usuario;
import com.duoc.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public Usuario actualizar(Long id, Usuario nuevosDatos) {
        Optional<Usuario> optional = usuarioRepository.findById(id);
        
        if (optional.isPresent()) {
            Usuario usuario = optional.get();
            usuario.setRut(nuevosDatos.getRut());
            usuario.setNombreCompleto(nuevosDatos.getNombreCompleto());
            usuario.setCorreo(nuevosDatos.getCorreo());
            return usuarioRepository.save(usuario);
        } else {
            return null;
        }
    }

    public boolean eliminar(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}