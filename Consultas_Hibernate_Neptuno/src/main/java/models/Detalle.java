package models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalles")
public class Detalle {

    @EmbeddedId
    private DetalleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("pedidoId")
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productoId")
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @Column(name = "precio_unidad", precision = 19, scale = 4)
    private BigDecimal precioUnidad;

    @Column(name = "cantidad")
    private Short cantidad;

    @Column(name = "descuento")
    private Double descuento;

    // Constructors
    public Detalle() {
    }

    public Detalle(Pedido pedido, Producto producto) {
        this.pedido = pedido;
        this.producto = producto;
        this.id = new DetalleId(pedido.getId(), producto.getId());
    }

    // Getters and Setters
    public DetalleId getId() {
        return id;
    }

    public void setId(DetalleId id) {
        this.id = id;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
        if (pedido != null && producto != null) {
            this.id = new DetalleId(pedido.getId(), producto.getId());
        }
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
        if (pedido != null && producto != null) {
            this.id = new DetalleId(pedido.getId(), producto.getId());
        }
    }

    public BigDecimal getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(BigDecimal precioUnidad) {
        this.precioUnidad = precioUnidad;
    }

    public Short getCantidad() {
        return cantidad;
    }

    public void setCantidad(Short cantidad) {
        this.cantidad = cantidad;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    // Business methods
    public BigDecimal calcularSubtotal() {
        if (precioUnidad == null || cantidad == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal subtotal = precioUnidad.multiply(new BigDecimal(cantidad));

        if (descuento != null && descuento > 0) {
            BigDecimal descuentoDecimal = BigDecimal.valueOf(descuento);
            BigDecimal montoDescuento = subtotal.multiply(descuentoDecimal);
            subtotal = subtotal.subtract(montoDescuento);
        }

        return subtotal;
    }

    @Override
    public String toString() {
        return "Detalle{" +
                "pedido=" + (pedido != null ? pedido.getId() : null) +
                ", producto=" + (producto != null ? producto.getProducto() : null) +
                ", precioUnidad=" + precioUnidad +
                ", cantidad=" + cantidad +
                ", descuento=" + descuento +
                '}';
    }
}