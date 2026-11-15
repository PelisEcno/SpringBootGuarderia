package com.guarderia2.guarderia2.controller.vista;

import com.guarderia2.guarderia2.entity.Usuarios;
import com.guarderia2.guarderia2.service.UsuariosService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuariosVistaController {
    private final UsuariosService service;
    public UsuariosVistaController(UsuariosService service){
        this.service = service;
    }
    @GetMapping
    public String listar(Model model){
        model.addAttribute("usuarios", service.listar());
        return "usuarios/lista";
    }
}
