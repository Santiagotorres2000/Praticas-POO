package com.praticasgpt;

public class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible = true;


    public Libro(String titulo, String autor, String isbn, boolean disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = disponible;
    }


    public String getTitulo() {
        return titulo;
    }


    public String getAutor() {
        return autor;
    }


    public String getIsbn() {
        return isbn;
    }


    public boolean isDisponible() { //por convencion usamos en boolean el is
        return disponible;
    }


    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // public Boolean prestar(boolean disponible){
    //     if (disponible == true) {
    //         System.out.println("Libro disponible...");
    //         disponible = false;
            
    //     }else{
    //         System.out.println("Libro no disponible...");
    //     }
    //     return disponible;

    // }
    public void prestar(){
        if (this.disponible) {
            System.out.println("Libro prestado con exito...");
            this.disponible = false;
            
        }else{
            System.out.println("Libro no disponible");
        }
    }

    public void devolver(){
        disponible = true;
        System.out.println("El libro ha sido devuelto, Gracias");
    }

    public String mostrarInformacion(){
        return String.format("Titulo: %s%nAutor:%s%nISBN:%s%nDisponible:%s%n",
        getTitulo(),getAutor(),getIsbn(),isDisponible()? "si" : "no");
    }
    


    
}
