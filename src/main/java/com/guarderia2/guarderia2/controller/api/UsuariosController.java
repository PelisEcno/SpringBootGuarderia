package com.guarderia2.guarderia2.controller.api;

import com.guarderia2.guarderia2.entity.Usuarios;
import com.guarderia2.guarderia2.service.UsuariosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {
    private final UsuariosService service;
    public UsuariosController(UsuariosService service){
        this.service = service;
    }

    @GetMapping
    public List<Usuarios> listar(){
        return service.listar();
    }
}
