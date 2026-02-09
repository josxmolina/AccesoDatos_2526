package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "titular")
public class Titular {
    
    @Id
    @Column(name = "dni_titular", length = 9)
    private String dniTitular;
    
    @Column(name = "nombre", length = 20)
    private String nombre;
    
    @Column(name = "domicilio", length = 20)
    private String domicilio;
    
    @Column(name = "cod_rest", length = 4)
    private String codRest;
    
    // Relación Many-to-One con Restaurante
    @ManyToOne
    @JoinColumn(name = "cod_rest", insertable = false, updatable = false)
    private Restaurante restaurante;
    
    // Relación Many-to-One con Localidad
    @ManyToOne
    @JoinColumn(name = "cod_rest")
    private Localidad localidad;
    
    public Titular() {
    }
    
    public Titular(String dniTitular) {
        this.dniTitular = dniTitular;
    }
    
    public String getDniTitular() {
        return dniTitular;
    }
    
    public void setDniTitular(String dniTitular) {
        this.dniTitular = dniTitular;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDomicilio() {
        return domicilio;
    }
    
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    
    public String getCodRest() {
        return codRest;
    }
    
    public void setCodRest(String codRest) {
        this.codRest = codRest;
    }
    
    public Restaurante getRestaurante() {
        return restaurante;
    }
    
    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }
    
    public Localidad getLocalidad() {
        return localidad;
    }
    
    public void setLocalidad(Localidad localidad) {
        this.localidad = localidad;
    }
    
    @Override
    public String toString() {
        return "Titular{" +
                "dniTitular='" + dniTitular + '\'' +
                ", nombre='" + nombre + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", codRest='" + codRest + '\'' +
                '}';
    }
}
