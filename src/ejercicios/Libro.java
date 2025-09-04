package ejercicios;

public class Libro {
    private String titulo;
    private String autor;
    private int numeroDePaginas;
    private int paginaActual;
    private boolean libroTerminado = false;
    
    public Libro(String titulo, String autor, int numeroDePaginas, int paginaActual){
        validarLibro(titulo,autor,numeroDePaginas,paginaActual);
        this.titulo = titulo;
        this.autor = autor;
        this.numeroDePaginas = numeroDePaginas;
        this.paginaActual = paginaActual;
    }
    
    private void validarLibro(String titulo, String autor, int numeroDePaginas, int paginaActual){
        validarTexto(titulo,"titulo");
        validarTexto(autor,"autor");
        validarIntegro(numeroDePaginas, "numero de paginas");
        validarIntegro(paginaActual, "numero de pagina actual");
    }
    
    private void validarTexto(String nombre, String mensaje){
        if(nombre == null || nombre.isEmpty() || nombre.isBlank() || nombre.length() < 2){
            throw new IllegalArgumentException("Nombre de " + mensaje + " invalido");
        }
    }
    
    private void validarIntegro(int integro, String mensaje){
        if (integro < 0){
            throw new IllegalArgumentException("El " + mensaje + " no puede ser menor que 0"); 
        }
    }
    
    public void avanzarPagina(){
        if(paginaActual < numeroDePaginas){
            paginaActual += 1;
            terminoLibro();
        }
    }
    
    public void retrocederPagina(){
        if(paginaActual > 0){
            paginaActual -= 1;
        }
    }
    
    private void terminoLibro(){
        if(paginaActual == numeroDePaginas){
            libroTerminado = true;
        }
    }
    
    public boolean verLibroTerminado(){
        return libroTerminado;
    }
    
    public int verPaginaActual(){
        return paginaActual;
    }
}
