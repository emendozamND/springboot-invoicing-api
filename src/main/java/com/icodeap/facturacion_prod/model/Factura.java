package com.icodeap.facturacion_prod.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table (name = "facturas")
@Setter
@Getter

public class Factura {
    private Integer id;
    private String numeroFactura;
    private BigDecimal subTotal;
    private BigDecimal total;
    private final double IVA = 0.15; //15% iva
    private LocalDateTime fechaCreado;
}
