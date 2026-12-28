package sensor.modelo;

public class SensorTemperatura implements Medible, Calibrable {

    private double lectura;

    public SensorTemperatura(double lectura) {
        this.lectura = lectura;
    }

    @Override
    public double obtenerValor() {
        return lectura;
    }

    @Override
    public String obtenerUnidad() {
        return "C";
    }

    @Override
    public boolean calibrar(double referencia) {
        lectura = referencia;
        return true;
    }
}
