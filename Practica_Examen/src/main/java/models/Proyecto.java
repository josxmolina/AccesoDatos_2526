package models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "proyecto")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "presupuesto")
    private double presupuesto;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @ManyToOne
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    // CORREGIDO: mappedBy apunta a 'private Proyecto proyecto' en Desarrollador
    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<Desarrollador> desarrolladores;

    public Proyecto() {}

    // Getters y Setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPresupuesto() { return presupuesto; }
    public void setPresupuesto(double presupuesto) { this.presupuesto = presupuesto; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }
    public List<Desarrollador> getDesarrolladores() { return desarrolladores; }
    public void setDesarrolladores(List<Desarrollador> desarrolladores) { this.desarrolladores = desarrolladores; }

    @Override
    public String toString() {
        return "Proyecto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", presupuesto=" + presupuesto +
                ", fechaInicio=" + fechaInicio +
                '}';
    }
}