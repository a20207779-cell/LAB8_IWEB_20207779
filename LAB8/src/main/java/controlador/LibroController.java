
package controlador;

import org.example.demo.daos.*;
import org.example.demo.beans.*;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class LibroController extends HttpServlet {

    private LibroDao libroDao = new LibroDao();
    private GeneroDao generoDao = new GeneroDao();
    private EditorialDao editorialDao = new EditorialDao();


    private Integer obtenerIntParam(HttpServletRequest request, String name) {
        try {
            String value = request.getParameter(name);
            return (value != null && !value.isEmpty()) ? Integer.parseInt(value) : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }


    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener filtros de la solicitud (Puntos 4 y 5)
        Integer generoFiltro = obtenerIntParam(request, "generoFiltro");
        Integer editorialFiltro = obtenerIntParam(request, "editorialFiltro");

        // Obtener listas desde los DAOs
        List<Libro> libros = libroDao.listarLibros(generoFiltro, editorialFiltro);
        List<Genero> generos = generoDao.listarTodos();
        List<Editorial> editoriales = editorialDao.listarTodos();

        // Pasar datos a la vista
        request.setAttribute("libros", libros);
        request.setAttribute("generos", generos);
        request.setAttribute("editoriales", editoriales);

        // Redirigir a la vista principal
        request.getRequestDispatcher("/libros.jsp").forward(request, response);
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String destination = "LibroController"; // Redirige al listado

        if ("crear".equals(action)) {

            try {
                // Obtener IDs de ComboBox (Punto 3)
                int generoId = obtenerIntParam(request, "genero_id");
                int editorialId = obtenerIntParam(request, "editorial_id");

                // Crear libro con los datos del formulario (se asume que los campos son leídos)
                Libro nuevoLibro = new Libro();

                nuevoLibro.setGenero(new Genero(generoId, null));
                nuevoLibro.setEditorial(new Editorial(editorialId, null));

                libroDao.create(nuevoLibro);
            } catch (Exception e) {
                request.setAttribute("error", "Error al crear: " + e.getMessage());
                destination = "crear_libro.jsp"; // Volver al formulario de creación en caso de error
            }
        } else if ("borrar".equals(action)) {

            try {
                int id = obtenerIntParam(request, "id");
                libroDao.delete(id); // El DAO lanza excepción si #premios > 0 (Punto 3)
            } catch (IllegalArgumentException e) {
                request.setAttribute("error", e.getMessage());
            } catch (Exception e) {
                request.setAttribute("error", "Error de base de datos al borrar.");
            }
        }

        response.sendRedirect(destination); // Redirigir para evitar doble submit
    }
}