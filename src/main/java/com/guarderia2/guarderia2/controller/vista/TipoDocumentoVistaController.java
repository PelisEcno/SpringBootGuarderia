package com.guarderia2.guarderia2.controller.vista;

import com.guarderia2.guarderia2.entity.TipoDocumento;
import com.guarderia2.guarderia2.service.TipoDocumentoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/tipos-documento")
public class TipoDocumentoVistaController {
    private final TipoDocumentoService service;

    public TipoDocumentoVistaController(TipoDocumentoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tipo", service.listar());
        return "tipoDocumento/listaTiposDocumento";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("tipo", new TipoDocumento());
        return "tipoDocumento/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute TipoDocumento tipoDocumento){
        service.guardar(tipoDocumento);
        return "redirect:/tipos-documento";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model, RedirectAttributes ra){
        TipoDocumento tipo = service.buscarPorId(id);
        if (tipo == null){
            ra.addFlashAttribute("error", "Error: no se encontro el Tipo de Documento con ID: " + id);
            return "redirect:/tipos-documento";
        }
        model.addAttribute("tipo", tipo);
        return "tipoDocumento/form";
    }
}
