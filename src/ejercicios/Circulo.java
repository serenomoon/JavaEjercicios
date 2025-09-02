package ejercicios;

public class Circulo {
    
    private double radio;
    
    public Circulo(double radio){
        validarValor(radio);
        this.radio = radio;
    }
    
    private void validarValor(double valor){
        if(valor <= 0){
            throw new IllegalArgumentException("Parametro invalido");
        }
    }
    
    public double calcularArea(){
        return Math.PI * Math.pow(radio, 2);
    }
    
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
    
    public void escalarCirculo(double porcentaje){
        double nuevoRadio = radio + ((porcentaje * radio)/100);
        validarValor(nuevoRadio); //Para poder achicarlo y que no pase el 0
        radio = nuevoRadio;
    }
    
    public void mostrarRadio(){
        System.out.println("Radio circulo: " + radio);
    }
    
}
