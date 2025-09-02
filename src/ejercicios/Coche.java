package ejercicios;

public class Coche {
    
    private String marca;
    private String modelo;
    private double kilometraje;
    private double combustibleRestante;
    
    private static final double CONSUMO_LITROS_POR_KM = 0.05;
    private static final double LITROS_TOTAL_TANQUE = 60;
    
    
    public Coche(String marca, String modelo, double kilometraje, double combustibleRestante){
        validarCoche(marca, modelo, kilometraje, combustibleRestante);
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
        this.combustibleRestante = combustibleRestante;
    }
    
    private void validarMarcaYModelo(String nombre, String mensaje){
        if(nombre == null || nombre.isEmpty() || nombre.isBlank() || nombre.length() < 2){
            throw new IllegalArgumentException(mensaje + " no existe");
        }
    }
    
    private void validarKmYComb(double valor){
        if(valor < 0){
            throw new IllegalArgumentException("Parametro menor a 0");
        }
    }
    
    private void validarCoche(String marca, String modelo, double kilometraje, double combustibleRestante){
        validarMarcaYModelo(marca, "Marca");
        validarMarcaYModelo(modelo, "Modelo");
        validarKmYComb(kilometraje);
        validarKmYComb(combustibleRestante);
    }
    
    public double kmPosibles(){
        return combustibleRestante / CONSUMO_LITROS_POR_KM;
    }
    
    private void validarRecargaCombustible(double recarga){
        if (recarga <= 0) {
            throw new IllegalArgumentException("No podes recargar litros negativos capo");
        }
        if ((recarga + combustibleRestante) > LITROS_TOTAL_TANQUE) {
            throw new IllegalArgumentException("La recarga es excesiva");
        }
    }
    
    public void recargarCombustible(double recarga){
        validarRecargaCombustible(recarga);
        combustibleRestante += recarga;
    }
    
    public double getCombustibleRestante(){
        return combustibleRestante;
    }
}
