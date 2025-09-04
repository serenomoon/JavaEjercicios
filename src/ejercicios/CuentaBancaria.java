package ejercicios;

public class CuentaBancaria {
    private double saldo;
    private String titular;
    private int numeroDeCuenta;
    
    public CuentaBancaria(double saldo, String titular, int numeroDeCuenta){
        validarCuentaIngresada(saldo, titular, numeroDeCuenta);
        this.saldo = saldo;
        this.titular = titular;
        this.numeroDeCuenta = numeroDeCuenta;
    }
    
    private void validarCuentaIngresada(double saldo, String titular, int numeroDeCuenta){
        validarFlotante(saldo, "saldo");
        validarTexto(titular, "Nombre del titular");
        validarIntegro(numeroDeCuenta, "numero de cuenta");
    }
    
    private void validarFlotante(double flotante, String mensaje){
        if (flotante < 0){
            throw new IllegalArgumentException("El " + mensaje + " no puede ser menor que 0"); 
        }
    }
    
    private void validarIntegro(int integro, String mensaje){
        if (integro < 0){
            throw new IllegalArgumentException("El " + mensaje + " no puede ser menor que 0"); 
        }
    }
        
    private void validarTexto(String texto, String mensaje){
        if(texto == null || texto.isEmpty() || texto.isBlank() || texto.length() < 2){
            throw new IllegalArgumentException(mensaje + " invalido");
        }
    }
    
    public void depositarDinero(double deposito){
        validarFlotante(deposito, "deposito");
        saldo += deposito;
    }
    
    public void retirarDinero(double retiro){
        validarFlotante(retiro, "retiro");
        if (retiro > saldo) {
            throw new IllegalArgumentException("Fondos insuficientes");
        }
        saldo -= retiro;
    }
    
    public double consultarSaldo(){
        return saldo;
    }
    
}
