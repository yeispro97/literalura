package com.aluracursos.literalura.model;

public enum Idioma {
    EN, ES, FR, PT, DE, IT, OTHER;

    public static Idioma fromCode(String code) {
        if (code == null) return OTHER;
        switch (code.toLowerCase()) {
            case "en": return EN;
            case "es": return ES;
            case "fr": return FR;
            case "pt": return PT;
            case "de": return DE;
            case "it": return IT;
            default: return OTHER;
        }
    }
}
