package com.company.poliza.service.impl;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;

import com.company.poliza.repository.*;
import com.company.poliza.service.IPolizaService;
import com.company.poliza.model.*;
import com.company.poliza.enums.Estados;

@Service
@RequiredArgsConstructor
public class PolizaService implements IPolizaService {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;

    @Override
    public List<Poliza> listar(String tipo, String estado) {
        return polizaRepository.findByTipoAndEstado(tipo, estado);
    }

    @Override
    public void renovar(Long id) {

        Poliza poliza = polizaRepository.findById(id).orElseThrow();

        if (Estados.CANCELADA.toString().equals(poliza.getEstado())) {
            throw new RuntimeException("No se puede renovar una póliza cancelada");
        }

        double ipc = 0.05;

        poliza.setCanonMensual(poliza.getCanonMensual() * (1 + ipc));
        poliza.setPrima(poliza.getCanonMensual() * 12);
        poliza.setEstado(Estados.RENOVADA.toString());

        polizaRepository.save(poliza);
    }

    @Override
    public void cancelar(Long id) {

        Poliza poliza = polizaRepository.findById(id).orElseThrow();

        poliza.setEstado(Estados.CANCELADA.toString());
        polizaRepository.save(poliza);

        riesgoRepository.findByPolizaId(id)
                .forEach(riesgo -> {
                    riesgo.setEstado(Estados.CANCELADA.toString());
                    riesgoRepository.save(riesgo);
                });
    }
}