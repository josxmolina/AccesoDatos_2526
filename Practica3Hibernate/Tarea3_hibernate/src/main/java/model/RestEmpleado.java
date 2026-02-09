package model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "rest_empleado")
public class RestEmpleado {
    
    @EmbeddedId
    private RestEmpleadoId id;
    
    @ManyToOne
    @MapsId("codRest")
    @JoinColumn(name = "cod_rest")
    private Restaurante restaurante;
    
    @ManyToOne
    @MapsId("dniEmpleado")
    @JoinColumn(name = "dni_empleado")
    private Empleado empleado;
    
    @Column(name = "funcion", length = 20)
    private String funcion;
    
    public RestEmpleado() {
    }
    
    public RestEmpleado(Restaurante restaurante, Empleado empleado, String funcion) {
        this.restaurante = restaurante;
        this.empleado = empleado;
        this.funcion = funcion;
        this.id = new RestEmpleadoId(restaurante.getCodRest(), empleado.getDniEmpleado());
    }
    
    public RestEmpleadoId getId() {
        return id;
    }
    
    public void setId(RestEmpleadoId id) {
        this.id = id;
    }
    
    public Restaurante getRestaurante() {
        return restaurante;
    }
    
    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }
    
    public Empleado getEmpleado() {
        return empleado;
    }
    
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    
    public String getFuncion() {
        return funcion;
    }
    
    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RestEmpleado)) return false;
        RestEmpleado that = (RestEmpleado) o;
        return Objects.equals(restaurante.getCodRest(), that.restaurante.getCodRest()) &&
               Objects.equals(empleado.getDniEmpleado(), that.empleado.getDniEmpleado());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(restaurante.getCodRest(), empleado.getDniEmpleado());
    }
    
    @Override
    public String toString() {
        return "RestEmpleado{" +
                "restaurante=" + restaurante.getCodRest() +
                ", empleado=" + empleado.getDniEmpleado() +
                ", funcion='" + funcion + '\'' +
                '}';
    }
    
    @Embeddable
    public static class RestEmpleadoId implements Serializable {
        
        @Column(name = "cod_rest")
        private String codRest;
        
        @Column(name = "dni_empleado")
        private String dniEmpleado;
        
        public RestEmpleadoId() {
        }
        
        public RestEmpleadoId(String codRest, String dniEmpleado) {
            this.codRest = codRest;
            this.dniEmpleado = dniEmpleado;
        }
        
        public String getCodRest() {
            return codRest;
        }
        
        public void setCodRest(String codRest) {
            this.codRest = codRest;
        }
        
        public String getDniEmpleado() {
            return dniEmpleado;
        }
        
        public void setDniEmpleado(String dniEmpleado) {
            this.dniEmpleado = dniEmpleado;
        }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof RestEmpleadoId)) return false;
            RestEmpleadoId that = (RestEmpleadoId) o;
            return Objects.equals(codRest, that.codRest) &&
                   Objects.equals(dniEmpleado, that.dniEmpleado);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(codRest, dniEmpleado);
        }
    }
}