import java.util.Scanner;

public class DetectorPrimo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Introduce un número entero positivo: ");
        int numero = scanner.nextInt();
        
        if (esPrimo(numero)) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }
        
        scanner.close();
    }
    
    public static boolean esPrimo(int n) {
        // Los números menores o iguales a 1 no son primos
        if (n <= 1) {
            return false;
        }
        
        // El 2 es el único número par que es primo
        if (n == 2) {
            return true;
        }
        
        // Si es par y no es 2, no es primo
        if (n % 2 == 0) {
            return false;
        }
        
        // Verificamos divisores desde 3 hasta la raíz cuadrada de n
        // Solo necesitamos verificar números impares
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false; // Encontramos un divisor, no es primo
            }
        }
        
        return true; // No encontramos divisores, es primo
    }
}