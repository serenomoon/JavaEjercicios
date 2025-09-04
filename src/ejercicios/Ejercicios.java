package ejercicios;

import rectangulo122.Rectangulo;

public class Ejercicios {
    public static void main(String[] args) {
        
        /*
        1. Clase Rectángulo:
            o Crea una clase Rectángulo con atributos ancho y alto de tipo double.
            o Implementa métodos para calcular el área y el perímetro del rectángulo.
            o Escribe un método esCuadrado() que devuelva true si el rectángulo es un cuadrado, es decir, si
            ancho y alto son iguales.
        */
        Rectangulo rec1 = new Rectangulo(4,5);
        Rectangulo rec2 = new Rectangulo(6,5);
        
        //Rectangulo rec3 = rec1.sumar(rec2); //Metodo de instancia
        //Rectangulo rec3 = Rectangulo.sumar(r1, r2); //Metodo de clase
        
        Rectangulo rec3 = rec1.sumar(rec2);
        
        System.out.println(rec1.getInfo());
        System.out.println(rec2.getInfo());
        System.out.println(rec3.getInfo());
        
        
        /*
        2. Clase Círculo:
            o Define una clase Círculo con un atributo radio de tipo double.
            o Crea métodos para calcular el área y la circunferencia del círculo.
            o Implementa un método para escalar el círculo, aumentando o disminuyendo su radio en un
            porcentaje dado.
        */
        Circulo cir1 = new Circulo(10);
        
        System.out.println(cir1.calcularArea());
        
        cir1.escalarCirculo(50);
        
        cir1.mostrarRadio();
        
        
        /*
        3. Clase Persona:
            o Desarrolla una clase Persona con los atributos nombre, edad, y altura (en metros).
            o Implementa un método esMayorDeEdad() que devuelva true si la persona es mayor de 18 años.
            o Agrega un método para calcular el índice de masa corporal (IMC) de la persona, dado su peso.
        */
        Persona per1 = new Persona("Carlos", 16, 1.69);
        
        System.out.println("IMC: " + per1.calcularImc(68));
        System.out.println("Es mayor?: " + per1.esMayorDeEdad());
        
        
        /*
        4. Clase Coche:
            o Crea una clase Coche con atributos marca, modelo, kilometraje, y combustibleRestante (en
            litros).
            o Escribe un método para calcular cuántos kilómetros puede recorrer el coche con el
            combustible restante, considerando un consumo fijo de combustible por kilómetro.
            o Implementa un método para "recargar" el combustible del coche.
        */
        
        Coche co1 = new Coche("Ford","Ea-123",100,30);
        
        System.out.println(co1.kmPosibles());
        System.out.println(co1.getCombustibleRestante());
        
        System.out.println("Recargo combustible");
        co1.recargarCombustible(30);
        System.out.println(co1.getCombustibleRestante());
        
        
        /*
        5. Clase CuentaBancaria:
            o Define una clase CuentaBancaria con atributos saldo, titular, y numeroDeCuenta.
            o Implementa métodos para depositar y retirar dinero, asegurándote de que no se permita retirar
            más de lo que hay en el saldo.
            o Crea un método para consultar el saldo actual de la cuenta.
        */
        CuentaBancaria cb = new CuentaBancaria(10.30, "Mario", 123456);
        
        System.out.println("Su saldo es de $" + cb.consultarSaldo());
        cb.depositarDinero(30.50);
        System.out.println("Su saldo es de $" + cb.consultarSaldo());
        cb.retirarDinero(20.50);
        System.out.println("Su saldo es de $" + cb.consultarSaldo());
        
        
        /*
        6. Clase Libro:
            o Diseña una clase Libro con atributos titulo, autor, numeroDePaginas, y paginaActual.
            o Implementa métodos para avanzar y retroceder páginas.
            o Crea un método que indique si el lector ha terminado de leer el libro.
        */
        
        Libro lib = new Libro("Cementerio de Animales", "Stephen Kink", 3, 0);
        
        System.out.println("Pagina actual: " + lib.verPaginaActual());
        lib.avanzarPagina();
        if(lib.verLibroTerminado()){System.out.println("Se termino el libro");}
        System.out.println("Pagina actual: " + lib.verPaginaActual());
        lib.retrocederPagina();
        System.out.println("Pagina actual: " + lib.verPaginaActual());
        lib.avanzarPagina();
        lib.avanzarPagina();
        lib.avanzarPagina();
        System.out.println("Pagina actual: " + lib.verPaginaActual());
        if(lib.verLibroTerminado()){System.out.println("Se termino el libro");}
        
        
        /*
        7. Clase Termómetro:
            o Crea una clase Termómetro con un atributo temperatura de tipo double.
            o Escribe métodos para convertir la temperatura de grados Celsius a Fahrenheit y viceversa.
            o Implementa un método que permita aumentar o disminuir la temperatura en un valor dado.
        */
}
    
}
