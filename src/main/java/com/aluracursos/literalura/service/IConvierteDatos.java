package com.aluracursos.literalura.service;

public interface IConvierteDatos {
    <T> T desdeJson(String json, Class<T> clazz);
}
