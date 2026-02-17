package Controller;

import model.Empleado;
import views.Vista;

public class Controlador {

    private Empleado modelo;
    private Vista vista;

    public Controlador(Vista vista) {
        this.vista = vista;
    }

    public void iniciar() {
        String nombre = vista.leerNombre();
        int horas = vista.leerHoras();
        double pago = vista.leerPagoHora();

        modelo = new Empleado(horas, nombre, pago);

        double salario = modelo.calcularSalario();
        String rango = modelo.determinarRango();
        vista.mostrarResultados(modelo.getNombre(), salario, rango);
    }
}
