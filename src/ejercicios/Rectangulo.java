
package rectangulo122;

public class Rectangulo {
    private double ancho;
    private double alto;
    
    
    public Rectangulo(double ancho, double alto){
        validarValores(ancho, alto);
        this.ancho = ancho;   
        this.alto = alto;                        
    }
    
    public double calcularArea(){
        return ancho * alto;
    }
    
    public double calcularPerimetro(){
        return 2*(ancho + alto);
    }
    
    public boolean esCuadrado(){
        return ancho == alto;
    }
    
    private void validarValores(double ancho, double alto){
        if(ancho <= 0 || alto <= 0){
            throw new IllegalArgumentException("Parametro invalido");
        }
    }
    
    
    //SUMAR RECTANGULOS
    //Metodo Instancia, lo usamos cuando las variables son de instancia, no static
    
    public Rectangulo sumar(Rectangulo otro){
        return new Rectangulo(ancho + otro.ancho, alto + otro.alto);
    }
    
    
    //Metodo Clase, lo usamos cuando las variables son de clase, statics
    
    //public static Rectangulo sumar(Rectangulo ra, Rectangulo rb){
    //    return new Rectangulo (ra.ancho + rb.ancho, ra.alto + rb.alto);
    //}
    //Utilizando el metodo:
    public static Rectangulo sumar(Rectangulo ra, Rectangulo rb){
        return ra.sumar(rb);
    }
    
    
    public String getInfo(){
        return "Ancho: " + ancho + "\nAlto: " + alto + "\n";
    }
}
