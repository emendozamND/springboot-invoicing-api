package com.icodeap.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RequestDetalleFacturaDTO {
    private Integer idProducto;
    private Integer cantidad;
    private BigDecimal precio;
    private BigDecimal total;
}
