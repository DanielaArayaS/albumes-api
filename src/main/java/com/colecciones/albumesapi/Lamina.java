package com.colecciones.albumesapi;

import jakarta.persistence.*;

@Entity
public class Lamina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo; // normal, especial, etc.
    private String imagen; // URL o path
    private boolean repetida;

    @ManyToOne
    @JoinColumn(name = "album_id")
    private Album album;

    // Constructores
    public Lamina() {
    }

    public Lamina(String nombre, String tipo, String imagen, boolean repetida, Album album) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.imagen = imagen;
        this.repetida = repetida;
        this.album = album;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public boolean isRepetida() {
        return repetida;
    }

    public void setRepetida(boolean repetida) {
        this.repetida = repetida;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }
}
