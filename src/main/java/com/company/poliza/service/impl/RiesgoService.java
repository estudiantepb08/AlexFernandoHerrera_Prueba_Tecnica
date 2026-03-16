package com.company.poliza.service.impl;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

import com.company.poliza.service.IRiesgoService;
import com.company.poliza.enums.*;
import com.company.poliza.repository.*;
import com.company.poliza.model.*;

@Service
@RequiredArgsConstructor
public class RiesgoService implements IRiesgoService {

    private final RiesgoRepository riesgoRepository;
    private final PolizaRepository polizaRepository;

    @Override
    public List<Riesgo> listar(Long polizaId) {
        return riesgoRepository.findByPolizaId(polizaId);
    }

    @Override
    public void agregar(Long polizaId) {

        Poliza poliza = polizaRepository.findById(polizaId).orElseThrow();

        if (!TipoPoliza.COLECTIVA.toString().equals(poliza.getTipo())) {
            throw new RuntimeException("Solo pólizas colectivas permiten múltiples riesgos");
        }

        Riesgo riesgo = new Riesgo();
        riesgo.setPolizaId(polizaId);
        riesgo.setEstado(Estados.ACTIVO.toString());

        riesgoRepository.save(riesgo);
    }

    @Override
    public void cancelar(Long id) {

        Riesgo riesgo = riesgoRepository.findById(id).orElseThrow();
        riesgo.setEstado(Estados.CANCELADO.toString());
        riesgoRepository.save(riesgo);
    }
}