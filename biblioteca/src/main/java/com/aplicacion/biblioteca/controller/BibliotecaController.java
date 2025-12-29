package com.aplicacion.biblioteca.controller;

import com.aplicacion.biblioteca.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BibliotecaController {
    private List<Libro> listaLibros = new ArrayList<>();

    public BibliotecaController() {
        listaLibros.add(new Libro(1L, "978-3-16-148410-0", "Cien Años de Soledad", "Gabriel García Márquez", 1967, true));
        listaLibros.add(new Libro(2L, "978-0-14-044913-6", "Don Quijote de la Mancha", "Miguel de Cervantes", 1605, true));
        listaLibros.add(new Libro(3L, "978-0-7432-7356-5", "1984", "George Orwell", 1949, false));
        listaLibros.add(new Libro(4L, "978-0-452-28423-4", "El Principito", "Antoine de Saint-Exupéry", 1943, true));
        listaLibros.add(new Libro(5L, "978-0-679-74558-7", "La Sombra del Viento", "Carlos Ruiz Zafón", 2001, false));
    }

    @GetMapping("/librosResponseEntity")
    ResponseEntity<List> traerLibros() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(listaLibros);
    }

    @GetMapping ("/libros/{id}")
    public ResponseEntity<Libro> obtenerLibroPorId(@PathVariable Long id){
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : listaLibros){
            if (l.getId().equals(id)){
                resultado.add(l);
            }
        }

        if (resultado.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body( resultado.get(0));
    }



    @GetMapping("/libros/buscar")
    public ResponseEntity<List<Libro>> buscarLibros(
            @RequestParam String autor,
            @RequestParam(required = false) Integer anioPublicacion) {

        List<Libro> resultado = new ArrayList<>();

        for (Libro l : listaLibros) {
            if (l.getAutor().equalsIgnoreCase(autor) &&
                    (anioPublicacion == null || l.getAnioPublicacion() == anioPublicacion)) {
                resultado.add(l);
            }
        }

        if (resultado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type", "application/json")
                .header("Cache-Control", "no-cache")
                .header("X-App-Version", "1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(resultado);
    }

    @PostMapping("/librosCrearResponseEntity")
    public ResponseEntity<Libro> crearLibroResponseEntity(@RequestBody Libro lib){
        listaLibros.add(lib);
        System.out.println("Libro creado");
        System.out.println("ID: " + lib.getId());
        System.out.println("ISBN: " + lib.getIsbn());
        System.out.println("Titulo: " + lib.getTitulo());
        System.out.println("Autor: " + lib.getAutor());
        System.out.println("Año de Publicacion: " + lib.getAnioPublicacion());
        System.out.println("Disponible: " + lib.isDisponible());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(lib);
    }

}
