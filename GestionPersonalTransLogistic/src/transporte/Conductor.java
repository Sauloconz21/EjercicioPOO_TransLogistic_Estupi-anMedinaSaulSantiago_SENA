package transporte;

public class Conductor extends Empleado implements Reportable {

    private int rutasAsignadas;

    public Conductor(String nombre, String cedula, double salarioBase, int rutasAsignadas) {
        super(nombre, cedula, salarioBase);
        this.rutasAsignadas = rutasAsignadas;
    }

    public int getRutasAsignadas() {
        return rutasAsignadas;
    }

    public void setRutasAsignadas(int rutasAsignadas) {
        this.rutasAsignadas = rutasAsignadas;
    }

    @Override
    public String describir() {
        return "Soy un conductor responsable del tranporte de mercancías✔";
    }

    @Override
    public double calcularPago() {
        return getSalarioBase() + (rutasAsignadas * 25000);
    }

    public void trabajar() {
        System.out.println("****El conductor está en ruta****");
    }

    public void trabajar(int horas) {
        System.out.println("El conductor trabajó " + horas + " horas.");
    }

    @Override
    public String generarReporte() {
        return "Conductor --- Nombre: " + getNombre() +
                ", Cédula: " + getCedula() +
                ", Salario Base: " + getSalarioBase() +
                ", Rutas Asignadas: " + rutasAsignadas +
                ", Pago Total: " + calcularPago();
    }
}
