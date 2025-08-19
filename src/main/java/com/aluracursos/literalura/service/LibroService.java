package com.aluracursos.literalura.service;

import com.aluracursos.literalura.dto.*;
import com.aluracursos.literalura.model.*;
import com.aluracursos.literalura.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private static final String API = "https://gutendex.com/books/?search=";

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final ConsumoAPI consumoAPI;
    private final ConvierteDatos convierteDatos;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.consumoAPI = new ConsumoAPI();
        this.convierteDatos = new ConvierteDatos();
    }

    @Transactional
    public Optional<Libro> buscarYGuardarPorTitulo(String titulo) {
        String url = API + URLEncoder.encode(titulo, StandardCharsets.UTF_8);
        String json = consumoAPI.obtener(url);
        DatosBusqueda datos = convierteDatos.desdeJson(json, DatosBusqueda.class);

        if (datos.getResults() == null || datos.getResults().isEmpty()) return Optional.empty();

        DatosLibro d = datos.getResults().get(0); // tomamos el primer resultado

        // Autor
        Autor autor = null;
        if (d.getAuthors() != null && !d.getAuthors().isEmpty()) {
            DatosAutor da = d.getAuthors().get(0);
            autor = autorRepository.findByNombreIgnoreCase(da.getName())
                    .orElseGet(() -> autorRepository.save(new Autor(da.getName(), da.getBirth_year(), da.getDeath_year())));
        }

        // Idioma (tomar el primero)
        Idioma idioma = Idioma.OTHER;
        if (d.getLanguages() != null && !d.getLanguages().isEmpty()) {
            idioma = Idioma.fromCode(d.getLanguages().get(0));
        }

        Libro libro = new Libro(d.getTitle(), idioma, d.getDownload_count(), autor);
        return Optional.of(libroRepository.save(libro));
    }

    public List<Libro> listarLibros() { return libroRepository.findAll(); }
    public List<Autor> listarAutores() { return autorRepository.findAll(); }
    public List<Autor> autoresVivosEn(Integer anio) { return autorRepository.autoresVivosEn(anio); }
    public List<Libro> librosPorIdioma(Idioma idioma) { return libroRepository.findByIdioma(idioma); }
}
