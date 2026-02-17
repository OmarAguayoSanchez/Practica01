
package views;

import java.util.Scanner;

public class Vista {
    private Scanner sc= new Scanner(System.in);
    
    public String leerNombre() {
        System.out.println("Nombre del empleado:");
        return sc.nextLine();
    }

    public int leerHoras() {
        System.out.println("Horas trabajadas:");
        return sc.nextInt();
    }

    public double leerPagoHora() {
        System.out.println("Pago por hora:");
        return sc.nextDouble();
    }
    public void mostrarResultados(String nombre, double salario, String rango) {
        System.out.println("\n--- Reporte de Empleado ---");
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario calculado: $" + salario);
        System.out.println("Rango: " + rango);
    }
}

