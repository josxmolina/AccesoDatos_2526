package model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "restaurante")
public class Restaurante {
    
    @Id
    @Column(name = "cod_rest", length = 4)
    private String codRest;
    
    @Column(name = "nombre", length = 20)
    private String nombre;
    
    @Column(name = "licencia_fiscal", length = 10)
    private String licenciaFiscal;
    
    @Column(name = "domicilio", length = 20)
    private String domicilio;
    
    @Column(name = "fecha_apertura")
    private LocalDate fechaApertura;
    
    @Column(name = "horario", length = 20)
    private String horario;
    
    @Column(name = "cod_localidad")
    private Integer codLocalidad;
    
    @ManyToOne
    @JoinColumn(name = "cod_localidad", insertable = false, updatable = false)
    private Localidad localidad;
    
    @OneToMany(mappedBy = "restaurante", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<RestEmpleado> empleados = new HashSet<>();
    
    public Restaurante() {
    }
    
    public Restaurante(String codRest) {
        this.codRest = codRest;
    }
    
    public String getCodRest() {
        return codRest;
    }
    
    public void setCodRest(String codRest) {
        this.codRest = codRest;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getLicenciaFiscal() {
        return licenciaFiscal;
    }
    
    public void setLicenciaFiscal(String licenciaFiscal) {
        this.licenciaFiscal = licenciaFiscal;
    }
    
    public String getDomicilio() {
        return domicilio;
    }
    
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    
    public LocalDate getFechaApertura() {
        return fechaApertura;
    }
    
    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }
    
    public String getHorario() {
        return horario;
    }
    
    public void setHorario(String horario) {
        this.horario = horario;
    }
    
    public Integer getCodLocalidad() {
        return codLocalidad;
    }
    
    public void setCodLocalidad(Integer codLocalidad) {
        this.codLocalidad = codLocalidad;
    }
    
    public Localidad getLocalidad() {
        return localidad;
    }
    
    public void setLocalidad(Localidad localidad) {
        this.localidad = localidad;
    }
    
    public Set<RestEmpleado> getEmpleados() {
        return empleados;
    }
    
    public void setEmpleados(Set<RestEmpleado> empleados) {
        this.empleados = empleados;
    }
    
    
    @Override
    public String toString() {
        return "Restaurante{" +
                "codRest='" + codRest + '\'' +
                ", nombre='" + nombre + '\'' +
                ", licenciaFiscal='" + licenciaFiscal + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", fechaApertura=" + fechaApertura +
                ", horario='" + horario + '\'' +
                '}';
    }
}