package com.festibank.microservicio_Movimiento.controller;


import com.festibank.microservicio_Movimiento.dto.movimiento.MovimientoRequestDTO;
import com.festibank.microservicio_Movimiento.dto.movimiento.MovimientoResponseDTO;
import com.festibank.microservicio_Movimiento.dto.movimiento.MovimientoResponseListDTO;
import com.festibank.microservicio_Movimiento.service.movimiento.IMovimientoService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/movimiento")
public class MovimientoController {

    @Autowired
    private IMovimientoService service;

    @GetMapping("/{id}")
    @Operation(description = "Obtiene toda la información de un movimiento determinado")
    public ResponseEntity<MovimientoResponseDTO> detalle(@PathVariable @Positive Long id){
        return ResponseEntity.ok(service.detalleId(id));
    }

    @GetMapping("/{cuentaId}/cuenta")
    @Operation(description = "Obtiene todos los movimiento de la cuenta")
    public ResponseEntity<MovimientoResponseListDTO> listar(@PathVariable @Positive Long cuentaId){
        return ResponseEntity.ok(service.listar(cuentaId));
    }

    @PutMapping("/{cuentaId}/credito")
    @Operation(description = "Se annade dinero a tu cuenta, pero pide nombre y password.Se hace para procedimiento visible.")
    public ResponseEntity<MovimientoResponseDTO> creditoConCuenta(@PathVariable @Positive Long cuentaId,
                                                                  @Valid @RequestBody MovimientoRequestDTO request){
        return ResponseEntity.ok(service.creditoConCuenta(request ,cuentaId));
    }


    @PutMapping("/{cuentaId}/interno/credito")
    @Operation(description = "Se annade dinero a tu cuenta, pero no pide nombre y password" +
            ".Se hace para procedimiento interno.")
    public ResponseEntity<MovimientoResponseDTO> creditoSinCuenta(@PathVariable @Positive Long cuentaId,
                                                                  @Valid @RequestBody BigDecimal dineno){
        return ResponseEntity.ok(service.creditoSinCuenta(dineno ,cuentaId));

    }

    @PutMapping("/{cuentaId}/debito")
    @Operation(description = "Se saca dinero a tu cuenta")
    public ResponseEntity<MovimientoResponseDTO> debito(@PathVariable @Positive Long cuentaId,
                                                        @Valid @RequestBody MovimientoRequestDTO request){
        return ResponseEntity.ok(service.debito(request ,cuentaId));
    }

}
