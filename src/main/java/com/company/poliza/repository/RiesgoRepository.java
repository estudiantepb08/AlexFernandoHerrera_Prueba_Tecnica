package com.company.poliza.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.poliza.model.Riesgo;
import java.util.List;

public interface RiesgoRepository extends JpaRepository<Riesgo, Long> {

    List<Riesgo> findByPolizaId(Long polizaId);
}