package com.company.poliza.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

import com.company.poliza.model.Poliza;
import com.company.poliza.service.IPolizaService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/polizas")
public class PolizaController {

    private final IPolizaService iPolizaService;

    @GetMapping
    public List<Poliza> listar(@RequestParam String tipo, @RequestParam String estado) {
        return iPolizaService.listar(tipo, estado);
    }

    @PostMapping("/{id}/renovar")
    public void renovar(@PathVariable Long id) {
        iPolizaService.renovar(id);
    }

    @PostMapping("/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        iPolizaService.cancelar(id);
    }
}