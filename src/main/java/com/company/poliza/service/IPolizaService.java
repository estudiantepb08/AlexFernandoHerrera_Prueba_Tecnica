package com.company.poliza.service;

import java.util.List;
import com.company.poliza.model.Poliza;

public interface IPolizaService {

    List<Poliza> listar(String tipo, String estado);

    void renovar(Long id);

    void cancelar(Long id);

}
