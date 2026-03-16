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
import com.company.poliza.model.Poliza;
import com.company.poliza.model.Riesgo;
import com.company.poliza.repository.PolizaRepository;
import com.company.poliza.repository.RiesgoRepository;

@ExtendWith(MockitoExtension.class)
public class PolizaServiceTest {

    @Mock
    private PolizaRepository polizaRepository;

    @Mock
    private RiesgoRepository riesgoRepository;

    @InjectMocks
    private PolizaService polizaService;

    private Poliza poliza;

    @BeforeEach
    void setUp() {
        poliza = new Poliza();
        poliza.setId(1L);
        poliza.setTipo("INDIVIDUAL");
        poliza.setEstado(Estados.ACTIVA.toString());
        poliza.setCanonMensual(100.0);
        poliza.setPrima(1200.0);
    }

    @Test
    void testListar() {
        List<Poliza> polizas = Arrays.asList(poliza);
        when(polizaRepository.findByTipoAndEstado("INDIVIDUAL", Estados.ACTIVA.toString())).thenReturn(polizas);

        List<Poliza> result = polizaService.listar("INDIVIDUAL", Estados.ACTIVA.toString());

        assertEquals(polizas, result);
        verify(polizaRepository).findByTipoAndEstado("INDIVIDUAL", Estados.ACTIVA.toString());
    }

    @Test
    void testRenovar() {
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));
        when(polizaRepository.save(any(Poliza.class))).thenReturn(poliza);

        polizaService.renovar(1L);

        assertEquals(Estados.RENOVADA.toString(), poliza.getEstado());
        assertEquals(105.0, poliza.getCanonMensual());
        assertEquals(1260.0, poliza.getPrima());
        verify(polizaRepository).save(poliza);
    }

    @Test
    void testRenovarPolizaCancelada() {
        poliza.setEstado(Estados.CANCELADA.toString());
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> polizaService.renovar(1L));
        assertEquals("No se puede renovar una póliza cancelada", exception.getMessage());
    }

    @Test
    void testRenovarPolizaNoEncontrada() {
        when(polizaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> polizaService.renovar(1L));
    }

    @Test
    void testCancelar() {
        when(polizaRepository.findById(1L)).thenReturn(Optional.of(poliza));
        when(polizaRepository.save(any(Poliza.class))).thenReturn(poliza);

        List<Riesgo> riesgos = Arrays.asList(new Riesgo());
        when(riesgoRepository.findByPolizaId(1L)).thenReturn(riesgos);
        when(riesgoRepository.save(any(Riesgo.class))).thenReturn(new Riesgo());

        polizaService.cancelar(1L);

        assertEquals(Estados.CANCELADA.toString(), poliza.getEstado());
        verify(polizaRepository).save(poliza);
        verify(riesgoRepository).findByPolizaId(1L);
        verify(riesgoRepository, times(1)).save(any(Riesgo.class));
    }

    @Test
    void testCancelarPolizaNoEncontrada() {
        when(polizaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> polizaService.cancelar(1L));
    }
}