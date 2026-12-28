package sensor.modelo;

import java.util.ArrayList;

public class PanelMediciones {

    private ArrayList<Medible> dispositivos = new ArrayList<>();

    public void agregar(Medible medible) {
        dispositivos.add(medible);
    }

    public double calcularPromedio() {

        if (dispositivos.isEmpty()) {
            return 0;
        }

        double suma = 0;

        for (Medible m : dispositivos) {
            suma += m.obtenerValor();
        }

        return suma / dispositivos.size();
    }

    public String generarResumen() {

        String resultado = "";

        for (Medible m : dispositivos) {

            resultado += "Valor: " + m.obtenerValor() +
                    " " + m.obtenerUnidad() + "\n";
        }

        return resultado;
    }
}
