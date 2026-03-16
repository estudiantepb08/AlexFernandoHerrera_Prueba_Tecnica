package com.company.poliza.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

import com.company.poliza.model.Riesgo;
import com.company.poliza.service.IRiesgoService;

@RestController
@RequiredArgsConstructor
public class RiesgoController {

    private final IRiesgoService iRiesgoService;

    @GetMapping("/polizas/{id}/riesgos")
    public List<Riesgo> listar(@PathVariable Long id) {
        return iRiesgoService.listar(id);
    }

    @PostMapping("/polizas/{id}/riesgos")
    public void agregar(@PathVariable Long id) {
        iRiesgoService.agregar(id);
    }

    @PostMapping("/riesgos/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        iRiesgoService.cancelar(id);
    }
}