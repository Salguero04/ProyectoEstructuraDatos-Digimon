package com.mycompany.proyectoestructuras1.models;

public class Digimon {
    private int id;
    private String nombre;
    private String tipo;
    private int nivel;
    private String ataque;

    public Digimon() {
    }

    public Digimon(int id, String nombre, String tipo, int nivel, String ataque) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.ataque = ataque;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public String getAtaque() {
        return ataque;
    }

    public void setAtaque(String ataque) {
        this.ataque = ataque;
    }

    @Override
    public String toString() {
        return "Digimon [" + nombre + " | Tipo: " + tipo + " | Nivel: " + nivel + " | Poder: " + ataque + "]";
    }
}
