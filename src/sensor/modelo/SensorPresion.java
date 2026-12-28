package sensor.modelo;

public class SensorPresion implements Medible {

    private double lectura;

    public SensorPresion(double lectura) {
        this.lectura = lectura;
    }

    @Override
    public double obtenerValor() {
        return lectura;
    }

    @Override
    public String obtenerUnidad() {
        return "bar";
    }
}
