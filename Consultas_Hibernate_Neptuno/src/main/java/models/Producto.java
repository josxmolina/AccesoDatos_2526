package models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "producto", nullable = false, length = 40, unique = true)
    private String producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @Column(name = "cantidad_por_unidad", length = 20)
    private String cantidadPorUnidad;

    @Column(name = "precio_unidad", precision = 19, scale = 4)
    private BigDecimal precioUnidad;

    @Column(name = "unidades_existencia")
    private Short unidadesExistencia;

    @Column(name = "unidades_pedido")
    private Short unidadesPedido;

    @Column(name = "nivel_nuevo_pedido")
    private Integer nivelNuevoPedido;

    @Column(name = "suspendido", nullable = false)
    private Boolean suspendido = false;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Detalle> detalles = new HashSet<>();

    // Constructors
    public Producto() {
    }

    public Producto(String producto) {
        this.producto = producto;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getCantidadPorUnidad() {
        return cantidadPorUnidad;
    }

    public void setCantidadPorUnidad(String cantidadPorUnidad) {
        this.cantidadPorUnidad = cantidadPorUnidad;
    }

    public BigDecimal getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(BigDecimal precioUnidad) {
        this.precioUnidad = precioUnidad;
    }

    public Short getUnidadesExistencia() {
        return unidadesExistencia;
    }

    public void setUnidadesExistencia(Short unidadesExistencia) {
        this.unidadesExistencia = unidadesExistencia;
    }

    public Short getUnidadesPedido() {
        return unidadesPedido;
    }

    public void setUnidadesPedido(Short unidadesPedido) {
        this.unidadesPedido = unidadesPedido;
    }

    public Integer getNivelNuevoPedido() {
        return nivelNuevoPedido;
    }

    public void setNivelNuevoPedido(Integer nivelNuevoPedido) {
        this.nivelNuevoPedido = nivelNuevoPedido;
    }

    public Boolean getSuspendido() {
        return suspendido;
    }

    public void setSuspendido(Boolean suspendido) {
        this.suspendido = suspendido;
    }

    public Set<Detalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(Set<Detalle> detalles) {
        this.detalles = detalles;
    }

    // Helper methods
    public void addDetalle(Detalle detalle) {
        detalles.add(detalle);
        detalle.setProducto(this);
    }

    public void removeDetalle(Detalle detalle) {
        detalles.remove(detalle);
        detalle.setProducto(null);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", producto='" + producto + '\'' +
                ", precioUnidad=" + precioUnidad +
                ", unidadesExistencia=" + unidadesExistencia +
                ", suspendido=" + suspendido +
                '}';
    }
}