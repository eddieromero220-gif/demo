package com.example.demo.services;

import java.util.ArrayList;
import java.util.Optional;

import com.example.demo.models.UsuarioModel;
import com.example.demo.repositories.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    @Autowired
    UsuarioRepository usuarioRepository;

    public ArrayList<UsuarioModel> obtenerUsuarios() {
        return (ArrayList<UsuarioModel>) usuarioRepository.findAll();
    }

    public UsuarioModel guardarUsuario(UsuarioModel usuario) {
        return usuarioRepository.save(usuario);
    }

    public Optional<UsuarioModel> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public ArrayList<UsuarioModel> obtenerPorPrioridad(Integer prioridad) {
        return usuarioRepository.findByPrioridad(prioridad);
    }

    public boolean eliminarUsuario(Long id) {
        try {
            usuarioRepository.deleteById(id);
            return true;
        } catch (Exception err) {
            return false;
        }
    }

    public UsuarioModel editarUsuario(Long id, UsuarioModel usuario) {
                return usuarioRepository.save(usuario);

        // Optional<UsuarioModel> data =usuarioRepository.findById(id);
        // // data.
        // usuarioRepository.up
        //  return usuarioRepository.findById(id).map(user -> {
        //      // Actualizamos los campos del usuario encontrado (user)
        //      // con los datos del usuario que llega por parámetro (usuario)
        //      user.setNombre(usuario.getNombre());
        //      user.setEmail(usuario.getEmail());
        //      user.setPrioridad(usuario.getPrioridad());

        //      // GUARDAMOS 'user', que es el que ya tiene el ID correcto
        //      return usuarioRepository.save(user);
        //  }).orElseGet(() -> {
        //      // Si no existe, le asignamos el ID del path y lo creamos
        //      usuario.setId(id);
        //      return usuarioRepository.save(usuario);
        //  });
        // return null;
    }

}
