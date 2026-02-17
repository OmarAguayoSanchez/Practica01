
package model;

public class Empleado {
    private int horas;
    private String nombre;
    private double pagoHora;

    public Empleado(int horas, String nombre, double pagoHora) {
        this.horas = horas;
        this.nombre = nombre;
        this.pagoHora = pagoHora;
    }
    public double calcularSalario() {
        return horas * pagoHora;
    }
    public String determinarRango(){
         if (calcularSalario() > 10000) {
            return "Empleado con salario alto.";
        } else {
          return "Empleado con salario regular.";
        }
    }

    public String getNombre() {
        return nombre;
    }
    
}
