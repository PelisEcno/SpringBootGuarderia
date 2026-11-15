package com.guarderia2.guarderia2.controller.vista;

import com.guarderia2.guarderia2.entity.Roles;
import com.guarderia2.guarderia2.service.RolesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/roles")
public class RolesVistaController {
    private final RolesService service;
    public RolesVistaController(RolesService service){
        this.service = service;
    }
    @GetMapping
    public String redirigir(){
        return "redirect:/roles/listar";
    }
    @GetMapping("/listar")
    public String listar(Model model){
        model.addAttribute("roles", service.listarRoles());
        return "roles/listaRoles";
    }
    @GetMapping("/nuevo")
    public String nuevoRol(Model model){
        model.addAttribute("roles", new Roles());
        return "roles/nuevoRol";
    }
    @PostMapping("/guardar")
    public String insertarRol(@ModelAttribute Roles rol){
        service.insertar(rol);
        return "redirect:/roles/listar";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes ra){
        Roles roles = service.buscarPorId(id);
        if (roles == null){
            ra.addFlashAttribute("error", "Error: no se encontro el rol con ID: " + id);
            return "redirect:/roles/listar";
        }
        model.addAttribute("roles", roles);
        return "roles/nuevoRol";
    }
}
