# LiterAlura 📚

Catálogo de libros en consola usando **Java 17**, **Spring Boot 3**, **Spring Data JPA**, **PostgreSQL** y la API pública **[Gutendex](https://gutendex.com/)**.  
Inspirado en la arquitectura del proyecto *Screenmatch* (entidades → repositorios → servicios → consola).

## Funcionalidades
1. Buscar libro por título (consulta Gutendex) y guardar en BD.
2. Listar libros registrados.
3. Listar autores registrados.
4. Listar autores vivos en un determinado año.
5. Listar libros por idioma.
6. Opción para salir.

## Arquitectura
- `model/` → Entidades JPA: `Libro`, `Autor`, enum `Idioma`.
- `repository/` → `LibroRepository`, `AutorRepository`.
- `service/` → `ConsumoAPI` (HttpClient), `ConvierteDatos` (Jackson), `LibroService` (lógica de negocio).
- `principal/Principal.java` → Menú de consola (`CommandLineRunner`).
- `dto/` → `DatosBusqueda`, `DatosLibro`, `DatosAutor` (mapeo de la API).

## Requisitos
- Java 17+
- Maven 3.9+
- PostgreSQL 14+ (o compatible)

## Configuración
Edita `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
> Crea la base de datos `literalura` en tu PostgreSQL y ajusta usuario/clave.

## Ejecutar
```bash
mvn spring-boot:run
```
La app abre un menú en consola.

## Endpoints de la API usada
- Búsqueda por título: `https://gutendex.com/books/?search={query}`

## Subir a GitHub
```bash
git init
git add .
git commit -m "feat: proyecto LiterAlura con Spring Boot y Gutendex"
git branch -M main
git remote add origin https://github.com/<tu-usuario>/literalura.git
git push -u origin main
```

## Notas
- Para simplificar, cuando Gutendex devuelve varios resultados se toma el **primer** libro.
- Para `Idioma` se usa el **primer** código de idiomas del libro; los códigos se normalizan al enum (`en`, `es`, `fr`, `pt`, `de`, `it`, otros → `OTHER`).

¡Listo para usar y extender! 🚀
