package transporte;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar datos del Conductor
        System.out.println("=== Registro de Conductor ===");
        System.out.print("👤Nombre: ");
        String nombreConductor = sc.nextLine();
        System.out.print("📃Cédula: ");
        String cedulaConductor = sc.nextLine();
        System.out.print("💰Salario base: ");
        double salarioConductor = sc.nextDouble();
        System.out.print("🚌Rutas asignadas: ");
        int rutas = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        Conductor conductor = new Conductor(nombreConductor, cedulaConductor, salarioConductor, rutas);

        // Solicitar datos del Mecánico
        System.out.println("\n=== Registro de Mecánico ===");
        System.out.print("👤Nombre: ");
        String nombreMecanico = sc.nextLine();
        System.out.print("📃Cédula: ");
        String cedulaMecanico = sc.nextLine();
        System.out.print("📊Salario base: ");
        double salarioMecanico = sc.nextDouble();
        System.out.print("🚗Vehículos revisados: ");
        int vehiculos = sc.nextInt();
        sc.nextLine();

        Mecanico mecanico = new Mecanico(nombreMecanico, cedulaMecanico, salarioMecanico, vehiculos);

        // Solicitar datos del Supervisor
        System.out.println("\n=== Registro de Supervisor ===");
        System.out.print("👤Nombre: ");
        String nombreSupervisor = sc.nextLine();
        System.out.print("📃Cédula: ");
        String cedulaSupervisor = sc.nextLine();
        System.out.print("💰Salario base: ");
        double salarioSupervisor = sc.nextDouble();
        System.out.print("👥Personal a cargo: ");
        int personal = sc.nextInt();

        Supervisor supervisor = new Supervisor(nombreSupervisor, cedulaSupervisor, salarioSupervisor, personal);

        // Crear arreglo de empleados
        Empleado[] empleados = {conductor, mecanico, supervisor};

        System.out.println("\n=== Información del personal ===");
        for (Empleado e : empleados) {
            System.out.println("\nTipo: " + e.getClass().getSimpleName());
            System.out.println("Descripción: " + e.describir());
            System.out.println("Pago calculado: $" + e.calcularPago());
        }

        // Métodos específicos
        System.out.println("\n=== Pruebas de métodos específicos ===");
        conductor.trabajar();
        conductor.trabajar(8);
        mecanico.repararVehiculo("ABC-123");
        supervisor.coordinar();

        // Método de sobrecargo del Supervisor
        System.out.println("Pago con bono del supervisor: $" + supervisor.calcularPago(500000));

        // Generar reporte del conductor (usa la interfaz)
        System.out.println("\n=== Reporte generado ===");
        System.out.println(conductor.generarReporte());

        sc.close();
    }
}
