package com.festibank.microservicio_Movimiento.service.movimiento;

import com.festibank.microservicio_Movimiento.dto.movimiento.MovimientoRequestDTO;
import com.festibank.microservicio_Movimiento.dto.movimiento.MovimientoResponseDTO;
import com.festibank.microservicio_Movimiento.dto.movimiento.MovimientoResponseListDTO;

import java.math.BigDecimal;


public interface IMovimientoService {

    MovimientoResponseDTO detalleId (Long id);
    MovimientoResponseListDTO listar (Long cuentaId);
    MovimientoResponseDTO creditoConCuenta (MovimientoRequestDTO request , Long cuentaId); // ingreso de dinero con cuenta
    MovimientoResponseDTO creditoSinCuenta (BigDecimal dinero , Long cuentaId); // ingreso de dinero con cuenta
    MovimientoResponseDTO debito (MovimientoRequestDTO request , Long cuentaId); // retirada de dinero

}
