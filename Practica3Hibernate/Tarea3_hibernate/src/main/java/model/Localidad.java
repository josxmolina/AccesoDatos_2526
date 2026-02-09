package model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "localidad")
public class Localidad {
    
    @Id
    @Column(name = "cod_localidad")
    private Integer codLocalidad;
    
    @Column(name = "nombre", length = 20)
    private String nombre;
    
    // Relación One-to-Many con Restaurante
    @OneToMany(mappedBy = "localidad")
    private Set<Restaurante> restaurantes = new HashSet<>();
    
    public Localidad() {
    }
    
    public Localidad(Integer codLocalidad) {
        this.codLocalidad = codLocalidad;
    }
    
    public Integer getCodLocalidad() {
        return codLocalidad;
    }
    
    public void setCodLocalidad(Integer codLocalidad) {
        this.codLocalidad = codLocalidad;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public Set<Restaurante> getRestaurantes() {
        return restaurantes;
    }
    
    public void setRestaurantes(Set<Restaurante> restaurantes) {
        this.restaurantes = restaurantes;
    }
    
    @Override
    public String toString() {
        return "Localidad{" +
                "codLocalidad=" + codLocalidad +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
