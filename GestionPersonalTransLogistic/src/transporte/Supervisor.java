package transporte;

public class Supervisor extends Empleado {

    private int personalACargo;

    public Supervisor(String nombre, String cedula, double salarioBase, int personalACargo) {
        super(nombre, cedula, salarioBase);
        this.personalACargo = personalACargo;
    }

    public int getPersonalACargo() {
        return personalACargo;
    }

    public void setPersonalACargo(int personalACargo) {
        this.personalACargo = personalACargo;
    }

    @Override
    public String describir() {
        return "Soy un supervisor de transporte y gestiono al personal.";
    }

    @Override
    public double calcularPago() {
        // 15% adicional por liderazgo
        return getSalarioBase() * 1.15;
    }

    // Sobrecarga del método calcularPago
    public double calcularPago(double bonoExtra) {
        return calcularPago() + bonoExtra;
    }

    public void coordinar() {
        System.out.println("El supervisor está coordinando las operaciones del día.");
    }
}
