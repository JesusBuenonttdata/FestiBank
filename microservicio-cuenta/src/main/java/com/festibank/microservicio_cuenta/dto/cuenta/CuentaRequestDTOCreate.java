package com.festibank.microservicio_cuenta.dto.cuenta;

import com.festibank.microservicio_cuenta.utils.TipoCuenta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CuentaRequestDTOCreate {

    @NotBlank(message = "El nombre no tiene que estar vació")
    private String nombre;

    @NotNull(message = "El tipo de cuenta es obligatorio")
    private TipoCuenta tipo;

}
