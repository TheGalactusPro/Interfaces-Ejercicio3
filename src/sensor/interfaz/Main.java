package sensor.interfaz;
import sensor.modelo.*;

public class Main {

    public static void main(String[] args) {

        Medible m1 = new SensorTemperatura(23.5);

        Medible m2 = new SensorPresion(1.2);

        PanelMediciones panel = new PanelMediciones();

        panel.agregar(m1);
        panel.agregar(m2);

        System.out.println("=== MEDICIONES ===");

        System.out.println(panel.generarResumen());

        System.out.println("Promedio: " +
                panel.calcularPromedio());

        Calibrable c = new SensorTemperatura(20.0);

        System.out.println("Calibrado: " +
                c.calibrar(25.0));
    }
}
