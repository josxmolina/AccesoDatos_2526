package models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DetalleId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "pedido_id")
    private Integer pedidoId;

    @Column(name = "producto_id")
    private Integer productoId;

    // Constructors
    public DetalleId() {
    }

    public DetalleId(Integer pedidoId, Integer productoId) {
        this.pedidoId = pedidoId;
        this.productoId = productoId;
    }

    // Getters and Setters
    public Integer getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Integer pedidoId) {
        this.pedidoId = pedidoId;
    }

    public Integer getProductoId() {
        return productoId;
    }

    public void setProductoId(Integer productoId) {
        this.productoId = productoId;
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetalleId detalleId = (DetalleId) o;
        return Objects.equals(pedidoId, detalleId.pedidoId) &&
                Objects.equals(productoId, detalleId.productoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pedidoId, productoId);
    }

    @Override
    public String toString() {
        return "DetalleId{" +
                "pedidoId=" + pedidoId +
                ", productoId=" + productoId +
                '}';
    }
}