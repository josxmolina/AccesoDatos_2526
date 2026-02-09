package models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "desarrollador")
public class Desarrollador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "rol", length = 50)
    private String rol;

    @Column(name = "sueldo")
    private double sueldo;

    // CORREGIDO 1: Muchos desarrolladores -> 1 Proyecto.
    // Antes tenías una lista, lo cual chocaba con la clase Proyecto.
    @ManyToOne
    @JoinColumn(name = "proyecto_id")
    private Proyecto proyecto;

    // CORREGIDO 2: Esto estaba bien, pero asegúrate del mappedBy
    @OneToOne(mappedBy = "desarrollador", cascade = CascadeType.ALL)
    private Ordenador ordenador;

    // CORREGIDO 3: No es @ManyToMany, es @OneToMany hacia la tabla intermedia
    // mappedBy apunta a 'private Desarrollador desarrollador' en DesarrolladorHabilidad
    @OneToMany(mappedBy = "desarrollador", cascade = CascadeType.ALL)
    private List<DesarrolladorHabilidad> desarrolladorHabilidades;

    public Desarrollador() {}

    // Getters y Setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public double getSueldo() { return sueldo; }
    public void setSueldo(double sueldo) { this.sueldo = sueldo; }

    // OJO AL CAMBIO AQUÍ: Get/Set de UN proyecto
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proyecto) { this.proyecto = proyecto; }

    public Ordenador getOrdenador() { return ordenador; }
    public void setOrdenador(Ordenador ordenador) { this.ordenador = ordenador; }
    public List<DesarrolladorHabilidad> getDesarrolladorHabilidades() { return desarrolladorHabilidades; }
    public void setDesarrolladorHabilidades(List<DesarrolladorHabilidad> desarrolladorHabilidades) { this.desarrolladorHabilidades = desarrolladorHabilidades; }

    @Override
    public String toString() {
        return "Desarrollador{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", rol='" + rol + '\'' +
                ", sueldo=" + sueldo +
                '}';
    }
}