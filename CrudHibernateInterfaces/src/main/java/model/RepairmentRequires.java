package model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "repairmentrequires")
public class RepairmentRequires {

    @EmbeddedId
    private RepairmentRequiresId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("partId")
    @JoinColumn(name = "part_id", nullable = false)
    private Parts part;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("repairmentId")
    @JoinColumn(name = "repairment_id", nullable = false)
    private Repairment repairment;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    public RepairmentRequires() {
    }

    public RepairmentRequires(Parts part, Repairment repairment, int quantity) {
        this.part = part;
        this.repairment = repairment;
        this.quantity = quantity;
        this.id = new RepairmentRequiresId(part.getPart_id(), repairment.getRepairmentId());
    }

    public RepairmentRequiresId getId() {
        return id;
    }

    public void setId(RepairmentRequiresId id) {
        this.id = id;
    }

    public Parts getPart() {
        return part;
    }

    public void setPart(Parts part) {
        this.part = part;
    }

    public Repairment getRepairment() {
        return repairment;
    }

    public void setRepairment(Repairment repairment) {
        this.repairment = repairment;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Clase embebida para la clave compuesta
    @Embeddable
    public static class RepairmentRequiresId implements Serializable {

        @Column(name = "part_id")
        private int partId;

        @Column(name = "repairment_id")
        private int repairmentId;

        public RepairmentRequiresId() {
        }

        public RepairmentRequiresId(int partId, int repairmentId) {
            this.partId = partId;
            this.repairmentId = repairmentId;
        }

        public int getPartId() {
            return partId;
        }

        public void setPartId(int partId) {
            this.partId = partId;
        }

        public int getRepairmentId() {
            return repairmentId;
        }

        public void setRepairmentId(int repairmentId) {
            this.repairmentId = repairmentId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            RepairmentRequiresId that = (RepairmentRequiresId) o;

            if (partId != that.partId) return false;
            return repairmentId == that.repairmentId;
        }

        @Override
        public int hashCode() {
            int result = partId;
            result = 31 * result + repairmentId;
            return result;
        }
    }
}