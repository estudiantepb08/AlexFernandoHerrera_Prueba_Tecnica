package com.company.poliza.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.company.poliza.enums.Estados;
import com.company.poliza.enums.TipoPoliza;
import com.company.poliza.model.Poliza;
import com.company.poliza.model.Riesgo;
import com.company.poliza.repository.PolizaRepository;
import com.company.poliza.repository.RiesgoRepository;

@ExtendWith(MockitoExtension.class)
public class RiesgoServiceTest {

    @Mock
    private RiesgoRepository riesgoRepository;

    @Mock
    private PolizaRepository polizaRepository;

    @InjectMocks
    private RiesgoService riesgoService;

    private Poliza poliza;
    private Riesgo riesgo;

    @BeforeEach
    void setUp() {
        poliza = new Poliza();
        poliza.setId(1L);
        poliza.setTipo(TipoPoliza.COLECTIVA.toString());

        riesgo = new Riesgo();
        riesgo.setId(1L);
        riesgo.setPolizaId(1L);
        riesgo.setEstado(Estados.ACTIVO.toString());
    }

    @Test
    void testListar() {
        List<Riesgo> riesgos = Arrays.asList(riesgo);
        when(riesgoRepository.findByPolizaId(1L)).thenReturn(riesgos);

        List<Riesgo> result = riesgoService.listar(1L);

        assertEquals(riesgos, result);
        verify(riesgoRepository).findByPolizaId(1L);
    }

    @Test
    void testAgregar() {
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));
        when(riesgoRepository.save(any(Riesgo.class))).thenReturn(riesgo);

        riesgoService.agregar(1L);

        verify(polizaRepository).findById(1L);
        verify(riesgoRepository).save(any(Riesgo.class));
    }

    @Test
    void testAgregarPolizaNoColectiva() {
        poliza.setTipo(TipoPoliza.INDIVIDUAL.toString());
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> riesgoService.agregar(1L));
        assertEquals("Solo pólizas colectivas permiten múltiples riesgos", exception.getMessage());
    }

    @Test
    void testAgregarPolizaNoEncontrada() {
        when(polizaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> riesgoService.agregar(1L));
    }

    @Test
    void testCancelar() {
        when(riesgoRepository.findById(1L)).thenReturn(Optional.of(riesgo));
        when(riesgoRepository.save(any(Riesgo.class))).thenReturn(riesgo);

        riesgoService.cancelar(1L);

        assertEquals(Estados.CANCELADO.toString(), riesgo.getEstado());
        verify(riesgoRepository).save(riesgo);
    }

    @Test
    void testCancelarRiesgoNoEncontrado() {
        when(riesgoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> riesgoService.cancelar(1L));
    }
}