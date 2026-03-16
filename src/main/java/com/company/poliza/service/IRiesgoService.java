package com.company.poliza.service;

import java.util.List;
import com.company.poliza.model.Riesgo;

public interface IRiesgoService {

    List<Riesgo> listar(Long polizaId);

    void agregar(Long polizaId);

    void cancelar(Long id);

}
