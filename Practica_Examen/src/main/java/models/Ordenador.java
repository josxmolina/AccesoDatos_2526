package models;

import jakarta.persistence.*;

@Entity
@Table(name = "ordenador")
public class Ordenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "marca", length = 50)
    private String marcas;

    @Column(name = "modelo", length = 50)
    private String modelo;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "desarrollador_id")
    private Desarrollador desarrollador;

    public Ordenador() {
    }

    public Desarrollador getDesarrollador() {
        return desarrollador;
    }

    public void setDesarrollador(Desarrollador desarrollador) {
        this.desarrollador = desarrollador;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarcas() {
        return marcas;
    }

    public void setMarcas(String marcas) {
        this.marcas = marcas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Ordenador{" +
                "id=" + id +
                ", marcas='" + marcas + '\'' +
                ", modelo='" + modelo + '\'' +
                ", desarrollador=" + desarrollador +
                '}';
    }
}
