package com.umg.bienestar.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "facturas", uniqueConstraints = {
        @UniqueConstraint(columnNames = "numero")
})
public class Factura {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String numero; // Único

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Cliente cliente;

    @OneToOne(fetch = FetchType.LAZY)
    private Cita cita;

    @Positive
    private double monto;

    private OffsetDateTime fechaEmision = OffsetDateTime.now();

    @Enumerated(EnumType.STRING)
    private EstadoFactura estado = EstadoFactura.PENDIENTE;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Cita getCita() { return cita; }
    public void setCita(Cita cita) { this.cita = cita; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public OffsetDateTime getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(OffsetDateTime fechaEmision) { this.fechaEmision = fechaEmision; }
    public EstadoFactura getEstado() { return estado; }
    public void setEstado(EstadoFactura estado) { this.estado = estado; }
}
