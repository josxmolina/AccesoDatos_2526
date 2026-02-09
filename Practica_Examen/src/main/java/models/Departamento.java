package models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "departamento")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Mejor IDENTITY para MySQL
    @Column(name = "id")
    private int id;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "presupuesto_anual")
    private double presupuestoAnual;

    // CORREGIDO: mappedBy apunta a la variable 'private Departamento departamento' en Proyecto
    @OneToMany(mappedBy = "departamento", cascade = CascadeType.ALL)
    private List<Proyecto> proyectos;

    public Departamento() {}

    // Getters y Setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPresupuestoAnual() { return presupuestoAnual; }
    public void setPresupuestoAnual(double presupuestoAnual) { this.presupuestoAnual = presupuestoAnual; }
    public List<Proyecto> getProyectos() { return proyectos; }
    public void setProyectos(List<Proyecto> proyectos) { this.proyectos = proyectos; }

    @Override
    public String toString() {
        return "Departamento{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", presupuestoAnual=" + presupuestoAnual +
                ", proyectos=" + proyectos +
                '}';
    }
}