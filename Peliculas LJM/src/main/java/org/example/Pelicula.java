package org.example;
public class Pelicula {
    private final int id, anio_estreno;
    private final String titulo, director, genero, formato;
    public Pelicula(int id, String titulo, String director, int anio_estreno, String genero, String formato) {
        this.id=id; this.titulo=titulo; this.director=director; this.anio_estreno=anio_estreno; this.genero=genero; this.formato=formato;
    }
    public int getId(){ return id; }
    public String getTitulo(){ return titulo; }
    public String getDirector(){ return director; }
    public int getAnio_estreno(){ return anio_estreno; }
    public String getGenero(){ return genero; }
    public String getFormato(){ return formato; }
    public String toString(){ return "ID: " + id + "\nTitulo: " + titulo + "\nDirector: " + director + "\nAnio: " + anio_estreno + "\nGenero: " + genero + "\nFormato: " + formato + "\n--------------------------------"; }
}
