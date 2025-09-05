package com.project.actividaad.model;


import jakarta.persistence.*;

@Entity
@Table(name = "Conductores", uniqueConstraints = {
        @UniqueConstraint(columnNames = "correo" )
})
public class Conductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nombre;

    private String correo;

    public Conductor() {}

    public Conductor (String nombre, String correo){
        this.nombre = nombre;
        this.correo = correo;

    }

    public long getId() {
        return id;
    }

    public String getCorreo() {
        return correo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setId (long id){
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}

