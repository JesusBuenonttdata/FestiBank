package com.festibank.microservicio_Movimiento.dto.transferencia;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferenciaRequestDTOCreate {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres")
    private String nombre;

    @Min(value = 1000, message = "La contraseña debe tener al menos 4 dígitos")
    @Max(value = 9999, message = "La contraseña no puede tener más de 4 dígitos")
    private Integer password;

    @NotNull(message = "La cuenta origen es obligatoria")
    @Positive(message = "La cuenta origen debe ser un número positivo")
    private Long cuentaOrigenId;

    @NotNull(message = "La cuenta destino es obligatoria")
    @Positive(message = "La cuenta destino debe ser un número positivo")
    private Long cuentaDestinoId;

    @NotNull(message = "El importe es obligatorio")
    @DecimalMin(value = "0.01", message = "El importe debe ser mayor que 0")
    @Digits(integer = 10, fraction = 2, message = "El importe solo puede tener 2 decimales")
    private BigDecimal importe;

    @NotBlank(message = "La referencia es obligatorio")
    private String referencia;
}
