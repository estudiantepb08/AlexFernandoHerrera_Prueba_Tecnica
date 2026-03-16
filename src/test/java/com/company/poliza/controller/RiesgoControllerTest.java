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
import com.company.poliza.model.Riesgo;
import com.company.poliza.service.impl.RiesgoService;

@WebMvcTest(RiesgoController.class)
public class RiesgoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RiesgoService riesgoService;

    @Test
    void testListar() throws Exception {
        Riesgo riesgo = new Riesgo();
        riesgo.setId(1L);
        riesgo.setPolizaId(1L);
        riesgo.setEstado(Estados.ACTIVO.toString());

        List<Riesgo> riesgos = Arrays.asList(riesgo);
        when(riesgoService.listar(1L)).thenReturn(riesgos);

        mockMvc.perform(get("/polizas/1/riesgos"))
                .andExpect(status().isOk());

        verify(riesgoService).listar(1L);
    }

    @Test
    void testAgregar() throws Exception {
        doNothing().when(riesgoService).agregar(1L);

        mockMvc.perform(post("/polizas/1/riesgos"))
                .andExpect(status().isOk());

        verify(riesgoService).agregar(1L);
    }

    @Test
    void testCancelar() throws Exception {
        doNothing().when(riesgoService).cancelar(1L);

        mockMvc.perform(post("/riesgos/1/cancelar"))
                .andExpect(status().isOk());

        verify(riesgoService).cancelar(1L);
    }
}