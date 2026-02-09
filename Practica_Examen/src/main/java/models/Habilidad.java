package models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "habilidad")
public class Habilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;

    // CORREGIDO: mappedBy apunta a 'private Habilidad habilidad' en la intermedia
    @OneToMany(mappedBy = "habilidad", cascade = CascadeType.ALL)
    private List<DesarrolladorHabilidad> desarrolladorHabilidades;

    public Habilidad() {}

    // Getters y Setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<DesarrolladorHabilidad> getDesarrolladorHabilidades() { return desarrolladorHabilidades; }
    public void setDesarrolladorHabilidades(List<DesarrolladorHabilidad> desarrolladorHabilidades) { this.desarrolladorHabilidades = desarrolladorHabilidades; }

    @Override
    public String toString() {
        return "Habilidad{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", desarrolladorHabilidades=" + desarrolladorHabilidades +
                '}';
    }

}