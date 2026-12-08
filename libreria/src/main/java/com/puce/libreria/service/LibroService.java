package com.puce.libreria.service;

import com.puce.libreria.entity.Libro;
import com.puce.libreria.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service

public class LibroService {

    /*Inyección de Dependencias*/

    @Autowired
    private LibroRepository libroRepository;


    //Leer - Select * from Libros;
    public List<Libro> leerLibros(){
        return libroRepository.findAll();
    }


    //Buscar(Leer) libro por ID - Select * from Libros where id=100;
    public Optional<Libro> buscarlibroById (Long id){
        return libroRepository.findById(id);
    }


    //Buscar libro por titulo - Select * from Libros where titulo = "...";
    public List<Libro> buscarLibroTitulo (String inputTitulo) {
        if (inputTitulo == null || inputTitulo.isEmpty()){
            return libroRepository.findAll();
        }else {
            return libroRepository.findByTitleContainingIgnoreCase(inputTitulo);
        }
    }


    //Guardar - Insert into Libro values(...);
    public Libro guardarLibro(Libro libro){
        libroRepository.save(libro);
        return libro;
    }


    //Actualizar - Update Libro set titulo="..." where id=102;
    public Libro actualizarLibro(Long id, Libro libro){
        Libro libroExistente = buscarlibroById(id)
                .orElseThrow(()-> new RuntimeException("Libro no existe."));
        libroExistente.setTitle(libro.getTitle());
        libroExistente.setEditorial(libro.getEditorial());
        libroExistente.setGenero(libro.getGenero());
        libroExistente.setPaginas(libro.getPaginas());
        libroExistente.setIsbn(libro.getIsbn());
        libroExistente.setAnioPublicacion(libro.getAnioPublicacion());
        libroExistente.setIdioma(libro.getIdioma());
        return libroRepository.save(libroExistente);
    }


    //Eliminar - Delete from Libro where id=190;
    public void eliminarLibro(Long id){
        Libro libroEliminar = buscarlibroById(id)
                .orElseThrow(()-> new RuntimeException("Libro no existe."));
        libroRepository.delete(libroEliminar);
        //libroRepository.deleteById(id); Se puede usar esto, pero puede crear un bucle
    }
}
