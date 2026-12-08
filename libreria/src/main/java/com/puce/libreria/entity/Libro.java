package com.puce.libreria.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
/*Opcional*/
@Table(name = "Libros")

public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(unique = true)
    @NotBlank
    @Pattern(regexp = "^[\\p{L}\\p{M}0-9 .,'\\-:!?]{1,150}$",
            message = "El título solo puede contener letras, números y signos básicos")
    @Size(max = 150)
    private String title;

    @NotBlank
    @Pattern(regexp = "^[\\p{L}\\p{M}0-9 .,'&\\-()]{1,150}$",
            message = "Ingrese una editorial válida")
    private String editorial;

    @NotBlank
    @Pattern(regexp = "^[\\p{L}\\p{M}0-9 .,'&/+\\-()]{1,100}$",
            message = "Ingrese un género válido")
    private String genero;

    @Min(value = 1, message = "Las páginas deben ser al menos 1")
    @Max(value = 10000, message = "Las páginas no pueden superar 10000")
    private int paginas;

    @Column(unique = true)
    @NotBlank
    @Pattern(regexp = "^(?:97[89][0-9 -]{10,14}|[0-9][0-9 -]{8,12}[0-9Xx])$",
            message = "Ingrese un ISBN-10 o ISBN-13 válido")
    private String isbn;

    @Min(value = 1450, message = "El año debe ser posterior a 1450")
    @Max(value = 2100, message = "Ingrese un año válido")
    private int anioPublicacion;

    @NotBlank
    @Pattern(regexp = "^[\\p{L}\\p{M}][\\p{L}\\p{M}0-9 .,'()\\-]{1,49}$",
            message = "Ingrese un idioma válido")
    private String idioma;

}
