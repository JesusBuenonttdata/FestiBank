package com.festibank.microservicio_cuenta.dto.usuario;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTO {

    @NotBlank(message = "El nombre no tiene que estar vació")
    private String nombre;

    @NotBlank(message = "Los apellidos no tiene que estar vació")
    private String apellidos;

    @NotEmpty
    @Email(message = "El email debe tener un formato válido")
    private String email;

    @Size(min = 10, max = 15)
    @Pattern(regexp = "\\d+")
    private String telefono;

    @Size(min = 5, max = 15)
    private String pais;

    @Size(min = 5, max = 15)
    private String localidad;


}
