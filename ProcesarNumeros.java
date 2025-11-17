package ParesImpares;

import java.util.Scanner;

public class ProcesarNumeros {
    private Scanner scanner;
    private int[] arregloOriginal;
    private int[] pares;
    private int[] impares;
    
    public void ejecutar() {
        scanner = new Scanner(System.in);
        
        System.out.print("¿Cuántos números deseas ingresar? ");
        int n = scanner.nextInt();
        
        arregloOriginal = new int[n];
        
        System.out.println("Ingresa " + n + " números enteros:");
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arregloOriginal[i] = scanner.nextInt();
        }
        
        separarParesImpares();
        ordenarArreglos();
        mostrarResultados();
        
        scanner.close();
    }
    
    private void separarParesImpares() {
        int contadorPares = 0;
        int contadorImpares = 0;
        
        for (int numero : arregloOriginal) {
            if (numero % 2 == 0) {
                contadorPares++;
            } else {
                contadorImpares++;
            }
        }
        
        pares = new int[contadorPares];
        impares = new int[contadorImpares];
        
        int indicePares = 0;
        int indiceImpares = 0;
        
        for (int numero : arregloOriginal) {
            if (numero % 2 == 0) {
                pares[indicePares] = numero;
                indicePares++;
            } else {
                impares[indiceImpares] = numero;
                indiceImpares++;
            }
        }
    }
    
    private void ordenarArreglos() {
       Sort.ordenar(pares);
        Sort.ordenar(impares);
    }
    
    private void mostrarResultados() {
        System.out.println("\n--- RESULTADOS ---");
        
        System.out.print("Arreglo original: ");
        imprimirArreglo(arregloOriginal);
        
        System.out.print("Arreglo de pares ordenado: ");
        imprimirArreglo(pares);
        
        System.out.print("Arreglo de impares ordenado: ");
        imprimirArreglo(impares);
    }
    
    private void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}