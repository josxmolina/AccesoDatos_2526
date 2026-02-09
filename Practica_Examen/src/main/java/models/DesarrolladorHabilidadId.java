package models;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DesarrolladorHabilidadId implements Serializable {

    private int desarrolladorId;
    private int habilidadId;

    public DesarrolladorHabilidadId() {
    }

    public DesarrolladorHabilidadId(int desarrolladorId, int habilidadId) {
        this.desarrolladorId = desarrolladorId;
        this.habilidadId = habilidadId;
    }

    public int getDesarrolladorId() {
        return desarrolladorId;
    }

    public void setDesarrolladorId(int desarrolladorId) {
        this.desarrolladorId = desarrolladorId;
    }

    public int getHabilidadId() {
        return habilidadId;
    }

    public void setHabilidadId(int habilidadId) {
        this.habilidadId = habilidadId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DesarrolladorHabilidadId that = (DesarrolladorHabilidadId) o;
        return Objects.equals(desarrolladorId, that.desarrolladorId) &&
                Objects.equals(habilidadId, that.habilidadId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(desarrolladorId, habilidadId);
    }
}