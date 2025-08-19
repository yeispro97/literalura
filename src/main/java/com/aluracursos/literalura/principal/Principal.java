package com.aluracursos.literalura.principal;

import com.aluracursos.literalura.model.*;
import com.aluracursos.literalura.service.LibroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class Principal implements CommandLineRunner {

    private final LibroService servicio;
    private final Scanner teclado = new Scanner(System.in);

    public Principal(LibroService servicio) {
        this.servicio = servicio;
    }

    @Override
    public void run(String... args) throws Exception {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(teclado.nextLine());
            } catch (Exception e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosEn();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("
===== LiterAlura =====");
        System.out.println("1 - Buscar libro por título (API Gutendex) y guardar");
        System.out.println("2 - Listar libros registrados");
        System.out.println("3 - Listar autores registrados");
        System.out.println("4 - Listar autores vivos en determinado año");
        System.out.println("5 - Listar libros por idioma");
        System.out.println("0 - Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void buscarLibroPorTitulo() {
        System.out.print("Ingrese el título a buscar: ");
        String titulo = teclado.nextLine();
        Optional<Libro> libro = servicio.buscarYGuardarPorTitulo(titulo);
        System.out.println(libro.map(l -> "Guardado: " + l).orElse("No se encontraron resultados."));
    }

    private void listarLibrosRegistrados() {
        List<Libro> libros = servicio.listarLibros();
        if (libros.isEmpty()) System.out.println("No hay libros registrados.");
        else libros.forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = servicio.listarAutores();
        if (autores.isEmpty()) System.out.println("No hay autores registrados.");
        else autores.forEach(System.out::println);
    }

    private void listarAutoresVivosEn() {
        System.out.print("Ingrese el año: ");
        try {
            int anio = Integer.parseInt(teclado.nextLine());
            List<Autor> autores = servicio.autoresVivosEn(anio);
            if (autores.isEmpty()) System.out.println("No se encontraron autores vivos en ese año.");
            else autores.forEach(System.out::println);
        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.print("Ingrese el código de idioma (en, es, fr, pt, de, it): ");
        String code = teclado.nextLine();
        Idioma idioma = Idioma.fromCode(code);
        List<Libro> libros = servicio.librosPorIdioma(idioma);
        if (libros.isEmpty()) System.out.println("No hay libros en ese idioma.");
        else libros.forEach(System.out::println);
    }
}
