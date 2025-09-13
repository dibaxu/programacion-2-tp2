/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practico2;
import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class Practico2 {
    static final double DESCUENTO = 0.10;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ejercicio 1");
        System.out.print("Ingrese un año: ");
        int año = scanner.nextInt();
        ejercicio1(año);
        
        System.out.println("\nEjercicio 2");
        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();
        System.out.print("Ingrese el tercer número: ");
        int num3 = scanner.nextInt();
        ejercicio2(num1, num2, num3);
        
        System.out.println("\nEjercicio 3");
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        ejercicio3(edad);
        
        System.out.println("\nEjercicio 4");
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        System.out.print("Categoría del proyecto (A,B o C): ");
        String categoria = scanner.next();
        ejercicio4(precio, categoria);
        
        System.out.println("\nEjercicio 5");
        ejercicio5();
        
        System.out.println("\nEjercicio 6");
        ejercicio6();
        
        System.out.println("\nEjercicio 7");
        ejercicio7();
        
        System.out.println("\nEjercicio 8");
        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = scanner.nextDouble();
        System.out.print("Ingrese el impuesto en porcentaje: ");
        double impuesto = scanner.nextDouble();
        System.out.print("Ingrese el descuento en porcentaje: ");
        double descuento = scanner.nextDouble();
        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
        System.out.println("El precio final del producto es: " + precioFinal);
        
        System.out.println("\nEjercicio 9");        
        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = Double.parseDouble(scanner.nextLine());  
        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = Double.parseDouble(scanner.nextLine());        
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.nextLine();
        double costoEnvio = calcularCostoEnvio(peso, zona);
        double totalCompra = calcularTotalCompra(precioProducto, costoEnvio);
        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + totalCompra);
        
        System.out.println("\nEjercicio 10");          
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = scanner.nextInt();
        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = scanner.nextInt();
        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = scanner.nextInt();
        int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
        
        System.out.println("\nEjercicio 11");  
        System.out.print("Ingrese el precio del producto: ");
        double precioProd = scanner.nextDouble();
        calcularDescuentoEspecial(precioProd);
        
        System.out.println("\nEjercicio 12");  
        modificarArrayPrecios();
        
        System.out.println("\nEjercicio 13");  
        arrayRecursivo();
        
        scanner.close();
    }
    
    /**
    * FUNCIONES POR EJERCICIO
    * */
    public static void ejercicio1(int año){
        if ((año % 4 == 0 && año % 100 !=0) || (año % 400 == 0)){
            System.out.println("El año " + año + " es bisiesto");
        } else {
            System.out.println("El año no es bisiesto");
        }
    }
    
    public static void ejercicio2(int a, int b, int c){
        int mayor = a;
        if (b > mayor) mayor = b;
        if (c > mayor) mayor = c;
        System.out.println("El mayor de los tres números es: " + mayor);
    }
    
    public static void ejercicio3(int edad){
        if (edad < 12){
            System.out.println("Niño");
        } else if (edad <= 17){
            System.out.println("Adolescente");
        } else if (edad <= 59){
            System.out.println("Adulto");
        } else {
            System.out.println("Adulto Mayor");
        }
    }
    
    public static void ejercicio4(double precio, String categoria) {
        double descuento = 0;        
        switch (categoria.toUpperCase()) {
            case "A":
                descuento = 0.10;
                break;
            case "B":
                descuento = 0.15;
                break;
            case "C":
                descuento = 0.20;
                break;
            default:
                System.out.println("Categoría no válida");
                return;
        }        
        double precioFinal = precio - (precio * descuento);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);
    }
    
    public static void ejercicio5(){
        Scanner scanner = new Scanner(System.in);
        int suma = 0;
        int numero;        
        do {
            System.out.println("Ingrese un número (0 para terminar): ");
            numero = scanner.nextInt();
            if (numero % 2 == 0 && numero != 0){
                suma += numero;
            }
        } while (numero != 0);
        System.out.println("La suma de numero pares es: " + suma);        
    }
    
    public static void ejercicio6() {
        Scanner scanner = new Scanner(System.in);
        int positivos = 0, negativos = 0, ceros = 0;        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int numero = scanner.nextInt();            
            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            } else {
                ceros++;
            }
        }        
        System.out.println("Resultados:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }    
    
    public static void ejercicio7() {
        Scanner scanner = new Scanner(System.in);
        int nota;        
        do {
            System.out.print("Ingrese una nota entre 0 y 10: ");
            nota = scanner.nextInt();
            if (nota < 0 || nota > 10) {
                System.out.println("Erro: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
        } while (nota < 0 || nota > 10);        
        System.out.println("Nota guardada correctamente.");
    }    
    
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        return precioBase + (precioBase * impuesto / 100) - (precioBase * descuento / 100);
    }    
    
    public static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) {
            return peso * 5;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            return peso * 10;
        } else {
            System.out.println("Zona no válida. Usando tarifa Nacional por defecto.");
            return peso * 5;
        }
    }
    
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }    
    
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }    
    
    public static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * DESCUENTO;
        double precioFinal = precio - descuentoAplicado;
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }    
    
    public static void modificarArrayPrecios() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};        
        System.out.println("Precios originales:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
        precios[2] = 129.99;        
        System.out.println("Precios modificados:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
    }
        
    public static void arrayRecursivo() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};        
        System.out.println("Precios originales:");
        imprimirArrayRecursivo(precios, 0);        
        precios[2] = 129.99;        
        System.out.println("Precios modificados:");
        imprimirArrayRecursivo(precios, 0);
    }
    
    public static void imprimirArrayRecursivo(double[] array, int indice) {
        if (indice >= array.length) {
            return;
        }
        System.out.println("Precio: $" + array[indice]);
        imprimirArrayRecursivo(array, indice + 1);
    }
}
