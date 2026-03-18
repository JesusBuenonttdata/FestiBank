package com.festibank.microservicio_cuenta.controller;

import com.festibank.microservicio_cuenta.dto.usuario.*;
import com.festibank.microservicio_cuenta.service.usuario.IUsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private IUsuarioService service;

    @GetMapping("/{id}")
    @Operation(description = "Obtiene un usuario con toda su información.")
    public ResponseEntity<UsuarioResponseDTODetalle> detalle(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(service.obtenerUsuarioPorId(id));
    }

    @GetMapping
    @Operation(description = "Obtiene un usuario con toda la información a traves" +
            "del nombre y la contraseña.")
    public ResponseEntity<UsuarioResponseDTODetalle> detallePorNombrePassword(
            @Valid @RequestBody UsuarioDTO usuarioDTO) {

        return ResponseEntity.ok(service.obtenerUsuarioPorNombreApellido(usuarioDTO));
    }

    @PostMapping
    @Operation(description = "Crea un usuario")
    public ResponseEntity<UsuarioResponseDTO> crear(
            @Valid @RequestBody UsuarioRequestDTOCreate usuarioRequestDTOCreate) {

        return new ResponseEntity<>(service.crear(usuarioRequestDTOCreate), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(description = "Edita un usuario entero , no edita nada de cuenta")
    public ResponseEntity<UsuarioResponseDTO>editar(@PathVariable @Positive Long id,
                                   @Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO){

        return ResponseEntity.ok(service.editar(id,usuarioRequestDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(description = "Elimina un determinado usuario por su Id")
    public ResponseEntity<Void> eliminar(@PathVariable @Positive Long id){
        service.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
