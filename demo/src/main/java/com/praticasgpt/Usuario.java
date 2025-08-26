package com.praticasgpt;

public class Usuario {
    private String name;
    private String id;
    private Libro [] libros;
    private int contadorLibros;


    public Usuario(String name, String id) {
        this.name = name;
        this.id = id;
        this.libros = new Libro[5];
        this.contadorLibros = 0;
    }
    


    public String getName() {
        return name;
    }


    public String getId() {
        return id;
    } 
    
    public void prestarLibro(Libro libro){
        if (!libro.isDisponible()){
            System.out.println("El libro ya esta prestado. no se puede prestar a "+ name);
            return; //verificacion si el libro esta disponible
        }
     for (int i = 0; i < libros.length; i++) {
        if (libros[i] == null) {
            libros[i] = libro;
            contadorLibros++;
            System.out.println("Libro prestado: " + libro.getTitulo());
            break;
        }
     }
     System.out.println("No se pueden prestar mas libros, limite alcanzado. ");
    }
    public void devolverLibro(Libro libro){
        for (int i = 0; i < libros.length; i++) {

              if (libros[i] != null && libros[i].getIsbn().equals(libro.getIsbn())) {
                libros[i] = null;
                contadorLibros--;
                libro.devolver();
                return;
              }
            
        }
       
    }

    public void mostrarLibrosPrestados() {
    System.out.println("Libros prestados por " + name + ":");
    boolean tieneLibros = false;

    for (Libro libro : libros) {
        if (libro != null) {
            System.out.println("- " + libro.getTitulo());
        }
    }
    if(!tieneLibros){
        System.out.println("Ningun libro prestado actualmente");
    }
}
}