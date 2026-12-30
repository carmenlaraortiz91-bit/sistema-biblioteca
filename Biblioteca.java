package com.carmen.sistemabiblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Biblioteca {

    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarLibro(Libro libro) {
        if (libro != null) {
            libros.add(libro);
        }
    }

    public List<Libro> getLibros() {
        return Collections.unmodifiableList(libros);
    }

    public int contarLibros() {
        return libros.size();
    }

    public void mostrarDisponibles() {
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println(
                    libro.getTitulo() + " - " + libro.getAutor()
                );
            }
        }
    }
}