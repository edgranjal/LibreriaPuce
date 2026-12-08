package com.puce.libreria.controller;

import com.puce.libreria.entity.Libro;
import com.puce.libreria.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class LibroController {


    //inyección de dependencia por campo
    @Autowired
    private LibroService libroService;


    //mostrar la lista libro
    @GetMapping
    public String mostrarLibros(@RequestParam(name = "inputLibro", required = false, defaultValue = "") String inputLibro, Model model){
        List<Libro> libros = libroService.buscarLibroTitulo(inputLibro);
        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);
        return "pages/librolista.html";
    }


    //GUARDAR
    @GetMapping("/formulario")
    public String mostrarformulario(Model model){
        Libro libro = new Libro();
        model.addAttribute("libro", libro);
        return "pages/libroform";
    }


    //ENVIAR LOS DATOS A LA BASE
    @PostMapping("/registrarLibro")
    public String guardarLibro(@Valid Libro libro, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "pages/libroform";
        }
        libroService.guardarLibro(libro);
        return "redirect:/libros";
    }


    //ACTUALIZAR
    @GetMapping("/actualizarLibro/{id}")
    public String actualizarLibro(@PathVariable long id, Model model){
        Optional<Libro> libro = libroService.buscarlibroById(id);
        model.addAttribute("libro", libro.orElseThrow(() -> new RuntimeException("Libro no existe.")));
        return "pages/libroform";
    }


    //ELIMINAR
    @GetMapping("/eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable long id){
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }
}
