package Prog.Avan;
public class ThermostatConnecte extends ObjetConnecte implements CapteurTemperature, Connectable {

    private int id_thermostat;
    @Override
    public double getTemperature() {

        return Math.random()*50; // simulation
    }

    public int getId_thermostat() {
        return id_thermostat;
    }
}