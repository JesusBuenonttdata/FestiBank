package com.festibank.microservicio_cuenta.dto.cuenta;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CuentaDTO {

    @NotBlank(message = "El nombre no tiene que estar vació")
    private String nombre;

    @NotNull(message = "La contraseña es obligatoria")
    @Min(value = 1000, message = "Debe tener al menos 4 dígitos")
    @Max(value = 9999, message = "No puede tener más de 4 dígitos")
    private Integer password;
}
