package com.guarderia2.guarderia2.service;

import com.guarderia2.guarderia2.entity.Usuarios;
import com.guarderia2.guarderia2.repository.UsuariosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuariosService {
    private final UsuariosRepository repository;
    public UsuariosService(UsuariosRepository repository){
        this.repository = repository;
    };
    public List<Usuarios> listar(){
        return repository.findAll();
    }
    public Usuarios insertar(Usuarios usuarios){
        return repository.save(usuarios);
    }
}
