package com.aluracursos.literalura.dto;

import java.util.List;

public class DatosBusqueda {
    private int count;
    private String next;
    private String previous;
    private List<DatosLibro> results;

    public int getCount() { return count; }
    public String getNext() { return next; }
    public String getPrevious() { return previous; }
    public List<DatosLibro> getResults() { return results; }
}
