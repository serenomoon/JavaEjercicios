package ejercicios;

public class Persona {
    
    private String nombre;
    private int edad;
    private double altura;
    
    public Persona(String nombre, int edad, double altura){
        validarPersona(nombre, edad, altura);
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
    }
    
    public boolean esMayorDeEdad(){
        return edad > 18;
    }
    
    private void validarEdad(int edad){
        if(edad <= 0 || edad > 122){ //La edad de la persona que mas vivio jaja
            throw new IllegalArgumentException("Parametro invalido");
        }
    }
    
    private void validarNombre(String nombre){
        if(nombre == null || nombre.isEmpty() || nombre.isBlank() || nombre.length() < 2){
            throw new IllegalArgumentException("Nombre invalido");
        }
    }
    
    private void validarAltura(double altura){
        if(altura < 0.6 || altura > 2.51){ //El mas pequeño y el mas alto de la historia
            throw new IllegalArgumentException("Parametro invalido");
        }
    }
    
    private void validarPeso(double peso){
        if(peso < 2 || peso > 635){ //El mas pesado del mundo
            throw new IllegalArgumentException("Parametro invalido");
        }
    }
    
    private void validarPersona(String nombre, int edad ,double altura) {
        validarEdad(edad);
        validarNombre(nombre);
        validarAltura(altura);
    }
    
    public double calcularImc(double peso){
        validarPeso(peso);
        return peso / Math.pow(altura, 2);
    }
    
}
