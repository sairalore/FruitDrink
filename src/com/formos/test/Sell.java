package com.formos.test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author saira
 */
public class Sell {
    private LocalDateTime date;
    private Juice juice;
    private Integer cantidad;
    private Double precio;
    private BigDecimal subtotal;

    public Sell(LocalDateTime date, Juice juice, Integer cantidad, Double precio, BigDecimal subtotal) {
        this.date = date;
        this.juice = juice;
        this.cantidad = cantidad;
        this.precio = precio;
        this.subtotal = subtotal;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Juice getJuice() {
        return juice;
    }

    public void setJuice(Juice juice) {
        this.juice = juice;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
