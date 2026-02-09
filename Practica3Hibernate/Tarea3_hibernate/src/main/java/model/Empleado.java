package model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleado")
public class Empleado {
    
    @Id
    @Column(name = "dni_empleado", length = 9)
    private String dniEmpleado;
    
    @Column(name = "nombre", length = 20, nullable = false)
    private String nombre;
    
    @Column(name = "domicilio", length = 20)
    private String domicilio;
    
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    
    @OneToMany(mappedBy = "empleado", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<RestEmpleado> restaurantes = new HashSet<>();
    
    public Empleado() {
    }
    
    public Empleado(String dniEmpleado) {
        this.dniEmpleado = dniEmpleado;
    }
    
    public String getDniEmpleado() {
        return dniEmpleado;
    }
    
    public void setDniEmpleado(String dniEmpleado) {
        this.dniEmpleado = dniEmpleado;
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
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public Set<RestEmpleado> getRestaurantes() {
        return restaurantes;
    }
    
    public void setRestaurantes(Set<RestEmpleado> restaurantes) {
        this.restaurantes = restaurantes;
    }
    
    @Override
    public String toString() {
        return "Empleado{" +
                "dniEmpleado='" + dniEmpleado + '\'' +
                ", nombre='" + nombre + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Empleado)) return false;
        Empleado empleado = (Empleado) o;
        return dniEmpleado != null && dniEmpleado.equals(empleado.getDniEmpleado());
    }
    
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}