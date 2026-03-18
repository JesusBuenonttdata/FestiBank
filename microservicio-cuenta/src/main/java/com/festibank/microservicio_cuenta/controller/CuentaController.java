package com.festibank.microservicio_cuenta.controller;

import com.festibank.microservicio_cuenta.dto.cuenta.*;
import com.festibank.microservicio_cuenta.service.cuenta.ICuentaService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;



@RestController
@RequestMapping("/cuenta")
public class CuentaController {

    @Autowired
    private ICuentaService service;

    @GetMapping("/{id}")
    @Operation(description = "Obtiene la información del nombre y password de una cuenta")
    public ResponseEntity<CuentaResponseDTOView> detalle(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(service.detallePorId(id));
    }

    @PostMapping
    @Operation(description = "Obtiene una cuenta con toda la información a traves" +
            "del nombre y la contraseña.")
    public ResponseEntity<CuentaResponseDTO> detallePorNombrePassword(
            @Valid @RequestBody CuentaDTO cuentaDTO ) {

        return ResponseEntity.ok(service.detallePorNombrePassword(cuentaDTO));
    }

    @GetMapping("/interna/{id}")
    @Operation(description = "Obtiene toda la información de la cuenta , excepto el password")
    public ResponseEntity<CuentaResponseDTO> detallePorIdCuenta(
            @PathVariable @Positive Long id) {
        return ResponseEntity.ok(service.detallePorIdCuenta(id));
    }


    @PostMapping("/{id}")
    @Operation(description = "Crea una cuenta")
    public ResponseEntity<CuentaResponseDTO> crear(
            @PathVariable @Positive Long id,
            @Valid @RequestBody CuentaRequestDTOCreate cuentaRequestDTOCreate) {

        return new ResponseEntity<>(service.crearPorIdUsuario(cuentaRequestDTOCreate , id),
        HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(description = "Edita una cuenta solo password y estado")
    public ResponseEntity<CuentaResponseDTO>editar(@PathVariable @Positive Long id,
                                                   @RequestBody CuentaRequestDTO cuentaRequestDTO){

        return ResponseEntity.ok(service.editar(id,cuentaRequestDTO));
    }

    @PutMapping("/saldo/{id}")
    @Operation(description = "Edita el dinero de una determinada cuenta")
    public ResponseEntity<CuentaResponseDTO> editarSaldo(@PathVariable @Positive Long id,
                                         @RequestBody BigDecimal dinero){

        return ResponseEntity.ok(service.editarSaldo(id , dinero));
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Elimina una determinada cuenta por su Id")
    public ResponseEntity<Void> eliminar(@PathVariable @Positive Long id){
        service.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
