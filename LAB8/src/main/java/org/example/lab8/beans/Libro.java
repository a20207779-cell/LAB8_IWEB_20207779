
package org.example.demo.beans;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private int paginas;
    private int premios;
    private Genero genero;
    private Editorial editorial;


    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getPremios() { return premios; }
    public Genero getGenero() { return genero; }
    public Editorial getEditorial() { return editorial; }


    public void setId(int id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setPremios(int premios) { this.premios = premios; }
    public void setGenero(Genero genero) { this.genero = genero; }
    public void setEditorial(Editorial editorial) { this.editorial = editorial; }
}
