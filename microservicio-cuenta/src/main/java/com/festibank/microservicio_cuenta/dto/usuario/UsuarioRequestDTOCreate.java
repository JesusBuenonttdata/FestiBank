package com.festibank.microservicio_cuenta.dto.usuario;

import com.festibank.microservicio_cuenta.anotacion.mayorDeEdad.MayorDeEdad;
import com.festibank.microservicio_cuenta.utils.TipoCuenta;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTOCreate {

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

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @MayorDeEdad
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El nombre de la cuenta no tiene que estar vació")
    private String nombreCuenta;

    @NotBlank(message = "La contraseña no tiene que estar vaciá")
    private String password;

    @NotNull(message = "El tipo de cuenta es obligatorio")
    private TipoCuenta tipoCuenta;

}
