package com.guarderia2.guarderia2.service;

import com.guarderia2.guarderia2.entity.Roles;
import com.guarderia2.guarderia2.repository.RolesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolesService {
    private final RolesRepository repository;
    public RolesService(RolesRepository repository){
        this.repository = repository;
    }
    public List<Roles> listarRoles() {
        return repository.findAll();
    }
    public Roles insertar(Roles rol){
        return repository.save(rol);
    }
    public Roles buscarPorId(Integer id){
        return repository.findById(id).orElse(null);
    }
}
