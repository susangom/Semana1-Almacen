
package com.susan.almacen.controllers;

import com.susan.almacen.dto.ventas.VentaRequest;
import com.susan.almacen.dto.ventas.VentaResponse;
import com.susan.almacen.services.ventas.VentaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@RequiredArgsConstructor
@Tag(name = "API Ventas", description = "Módulo de Ventas (Lógica Transaccional y Stock)")
public class VentaController {

    private final VentaService ventaService;

    @GetMapping
    public List<VentaResponse> listar() {
        return ventaService.listar();
    }

    @GetMapping("/canceladas")
    public List<VentaResponse> listarCanceladas() {
        return ventaService.listarCanceladas();
    }

    @GetMapping("/{id}")
    public VentaResponse obtenerPorId(@PathVariable Long id) {
        return ventaService.obtenerPorIdActiva(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VentaResponse registrar(
            @Valid @RequestBody VentaRequest request) {
        return ventaService.registrar(request);
    }

    @PutMapping("/{id}/cancelar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@PathVariable Long id) {
        ventaService.cancelar(id);
    }
}
