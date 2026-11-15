package com.guarderia2.guarderia2.controller.api;

import com.guarderia2.guarderia2.entity.Roles;
import com.guarderia2.guarderia2.service.RolesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolesController {
    private final RolesService service;
    public RolesController(RolesService service){
        this.service = service;
    }
    @GetMapping("/listar")
    public List<Roles> listarRoles(){
        return service.listarRoles();
    }
}
