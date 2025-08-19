package com.aluracursos.literalura.dto;

import java.util.List;

public class DatosLibro {
    private String title;
    private java.util.List<DatosAutor> authors;
    private java.util.List<String> languages;
    private Integer download_count;

    public String getTitle() { return title; }
    public List<DatosAutor> getAuthors() { return authors; }
    public List<String> getLanguages() { return languages; }
    public Integer getDownload_count() { return download_count; }
}
