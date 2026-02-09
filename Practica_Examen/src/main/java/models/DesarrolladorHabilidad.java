package models;

import jakarta.persistence.*;

@Entity
@Table(name = "desarrollador_habilidad")
public class DesarrolladorHabilidad {

    @EmbeddedId
    private DesarrolladorHabilidadId id = new DesarrolladorHabilidadId();

    @ManyToOne
    @MapsId("desarrolladorId")
    @JoinColumn(name = "desarrollador_id")
    private Desarrollador desarrollador; // <--- ESTE ES EL NOMBRE PARA EL mappedBy

    @ManyToOne
    @MapsId("habilidadId")
    @JoinColumn(name = "habilidad_id")
    private Habilidad habilidad; // <--- ESTE ES EL NOMBRE PARA EL mappedBy

    @Column(name = "nivel")
    private int nivel;

    public DesarrolladorHabilidad() {}

    // Getters y Setters
    public DesarrolladorHabilidadId getId() { return id; }
    public void setId(DesarrolladorHabilidadId id) { this.id = id; }
    public Desarrollador getDesarrollador() { return desarrollador; }
    public void setDesarrollador(Desarrollador desarrollador) {
        this.desarrollador = desarrollador;
        if(desarrollador != null) this.id.setDesarrolladorId(desarrollador.getId());
    }
    public Habilidad getHabilidad() { return habilidad; }
    public void setHabilidad(Habilidad habilidad) {
        this.habilidad = habilidad;
        if(habilidad != null) this.id.setHabilidadId(habilidad.getId());
    }
    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    @Override
    public String toString() {
        return "DesarrolladorHabilidad{" +
                "id=" + id +
                ", desarrollador=" + desarrollador +
                ", habilidad=" + habilidad +
                ", nivel=" + nivel +
                '}';
    }


}