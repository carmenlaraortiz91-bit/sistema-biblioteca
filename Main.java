package com.carmen.sistemabiblioteca;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca("Biblioteca UTEQ");

        Libro libro1 = new Libro("El Principito", "Antoine de Saint-Exupery", 96);
        Libro libro2 = new Libro("Don Quijote", "Miguel de Cervantes", 863);
        Libro libro3 = new Libro("Cien anos de soledad", "Gabriel Garcia Marquez", 471);

        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);

        System.out.println("BIBLIOTECA: " + biblioteca.getNombre());

        System.out.println("\nPRUEBA 1: Agregar tres libros");
        System.out.println("Total de libros: " + biblioteca.contarLibros());

        System.out.println("\nPRUEBA 2: Prestar un libro");
        libro1.prestar();
        System.out.println("Libros disponibles:");
        biblioteca.mostrarDisponibles();

        System.out.println("\nPRUEBA 3: Agregar null");
        biblioteca.agregarLibro(null);
        System.out.println("Total de libros: " + biblioteca.contarLibros());

        System.out.println("\nPRUEBA 4: Modificar la lista desde fuera");

        try {
            biblioteca.getLibros().add(
                new Libro("Nuevo libro", "Autor", 100)
            );
        } catch (UnsupportedOperationException e) {
            System.out.println("Operacion no permitida.");
            System.out.println("La lista no se puede modificar desde fuera.");
        }

        System.out.println("Total final: " + biblioteca.contarLibros());
    }
}