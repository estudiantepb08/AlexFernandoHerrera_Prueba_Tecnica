package com.company.poliza.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.poliza.model.Poliza;
import java.util.List;

public interface PolizaRepository extends JpaRepository<Poliza, Long> {

    List<Poliza> findByTipoAndEstado(String tipo, String estado);
}