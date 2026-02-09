package models;


import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "empresa", nullable = false, length = 40, unique = true)
    private String empresa;

    @Column(name = "contacto", length = 30)
    private String contacto;

    @Column(name = "cargo_contacto", length = 30)
    private String cargoContacto;

    @Column(name = "direccion", length = 60)
    private String direccion;

    @Column(name = "ciudad", length = 15)
    private String ciudad;

    @Column(name = "region", length = 15)
    private String region;

    @Column(name = "cp", length = 10)
    private String cp;

    @Column(name = "pais", length = 15)
    private String pais;

    @Column(name = "telefono", length = 24)
    private String telefono;

    @Column(name = "fax", length = 24)
    private String fax;

    @Column(name = "web", columnDefinition = "TEXT")
    private String web;

    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Producto> productos = new HashSet<>();

    // Constructors
    public Proveedor() {
    }

    public Proveedor(String empresa) {
        this.empresa = empresa;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getCargoContacto() {
        return cargoContacto;
    }

    public void setCargoContacto(String cargoContacto) {
        this.cargoContacto = cargoContacto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public Set<Producto> getProductos() {
        return productos;
    }

    public void setProductos(Set<Producto> productos) {
        this.productos = productos;
    }

    // Helper methods
    public void addProducto(Producto producto) {
        productos.add(producto);
        producto.setProveedor(this);
    }

    public void removeProducto(Producto producto) {
        productos.remove(producto);
        producto.setProveedor(null);
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "id=" + id +
                ", empresa='" + empresa + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", pais='" + pais + '\'' +
                '}';
    }
}