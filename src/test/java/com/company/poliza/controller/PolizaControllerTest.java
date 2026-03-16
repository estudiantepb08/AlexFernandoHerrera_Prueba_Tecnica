package com.company.poliza.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.company.poliza.enums.Estados;
import com.company.poliza.model.Poliza;
import com.company.poliza.service.IPolizaService;

@WebMvcTest(PolizaController.class)
public class PolizaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IPolizaService polizaService;

    @Test
    void testListar() throws Exception {
        Poliza poliza = new Poliza();
        poliza.setId(1L);
        poliza.setTipo("INDIVIDUAL");
        poliza.setEstado(Estados.ACTIVA.toString());

        List<Poliza> polizas = Arrays.asList(poliza);
        when(polizaService.listar("INDIVIDUAL", Estados.ACTIVA.toString())).thenReturn(polizas);

        mockMvc.perform(get("/polizas")
                .param("tipo", "INDIVIDUAL")
                .param("estado", Estados.ACTIVA.toString()))
                .andExpect(status().isOk());

        verify(polizaService).listar("INDIVIDUAL", Estados.ACTIVA.toString());
    }

    @Test
    void testRenovar() throws Exception {
        doNothing().when(polizaService).renovar(1L);

        mockMvc.perform(post("/polizas/1/renovar"))
                .andExpect(status().isOk());

        verify(polizaService).renovar(1L);
    }

    @Test
    void testCancelar() throws Exception {
        doNothing().when(polizaService).cancelar(1L);

        mockMvc.perform(post("/polizas/1/cancelar"))
                .andExpect(status().isOk());

        verify(polizaService).cancelar(1L);
    }
}