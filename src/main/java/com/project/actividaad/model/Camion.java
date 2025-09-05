package com.project.actividaad.model;

import jakarta.persistence.*;

@Entity
@Table(name = "camiones", uniqueConstraints = {
        @UniqueConstraint(columnNames = "placa")
})
public class Camion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String placa;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "conductor_id", nullable = false)
    private Conductor conductor;

    public Camion () {}

    public Camion (String placa, Conductor conductor){
        this.placa = placa;
        this.conductor = conductor;

    }
    public Long getId () {
        return id;
    }
    public String getPlaca () {
        return placa;
    }
    public Conductor getConductor() {
        return conductor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }
}
