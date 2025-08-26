package com;

import com.praticasgpt.Libro;
import com.praticasgpt.Usuario;

public class Biblioteca {
    private Libro [] libros;
    private Usuario [] usuarios;
    private int contadorUsuarios;
    private int contadorLibros;


    public Biblioteca(int contadorUsuarios, int contadorLibros){
        this.libros = new Libro[50];
        this.usuarios = new Usuario[20];
        this.contadorUsuarios = 0;
        this.contadorLibros = 0;

    }
    public void registrarUsuario(Usuario usuario){
        if (contadorUsuarios < usuarios.length) { // verificacion si hay espacio para mas usuarios
            usuarios[contadorUsuarios] = usuario;
            contadorUsuarios++;
            System.out.println("Usuario registrado: " + usuario.getName());
        }
        else {
            System.out.println("No se pueden registrar mas usuarios.");
        }
    }
    public void registrarLibro(Libro libro){
        if (contadorLibros < libros.length) { // verificacion si hay espacio para mas libros
            libros[contadorLibros] = libro;
            contadorLibros++;
            System.out.println("Libro nuevo registrado: " + libro.getTitulo());
            
        }else{
            System.out.println("No se pueden registar mas libros. ");
        }

    }
    public Libro buscarLibroPorTitulo(String titulo){
       for (int i = 0; i < libros.length; i++) {
        if (libros[i] !=null && libros[i].getTitulo().equals(titulo)) {
            System.out.println("Libro encontrado: "+ libros[i].getTitulo());
            return libros[i];
        }
       }
       System.out.println("Libro no encontrado." + titulo);
       return null;
    }
    public void prestarLibro(String titulo, Usuario usuario) {
    Libro libro = buscarLibroPorTitulo(titulo); // obtenemos el libro
    
    if (libro != null) { // existe en la biblioteca
        if (libro.isDisponible()) { 
            usuario.prestarLibro(libro); // el usuario lo toma prestado
        } else {
            System.out.println("El libro '" + titulo + "' no está disponible.");
        }
    } else {
        System.out.println("El libro '" + titulo + "' no existe en la biblioteca.");
    }
  }
  public void devolverLibro(String titulo, Usuario usuario){
    Libro libro = buscarLibroPorTitulo(titulo);

    if (libro != null) {
        usuario.devolverLibro(libro);
        
    }else{
        System.out.println("Libro no encontrado.");
    }
  }
 

}
