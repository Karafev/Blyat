package Prog.Avan;

import java.util.ArrayList;
import java.util.List;

public class maisonConnectee extends ObjetConnecte implements Connectable {

    List<String> listLampe = new ArrayList();
    List<String> listThermostat = new ArrayList();
    List<String> listCamera = new ArrayList();
    private String wifiSSID;

    public maisonConnectee(List<String> listLampe, List<String> listThermostat, List<String> listCamera, String wifiSSID) {
        this.listLampe = listLampe;
        this.listCamera = listCamera;
        this.listThermostat = listThermostat;
        this.wifiSSID = wifiSSID;
    }

    public void ajoutLampe(){

    }
    public void ajoutCamera(){

    }
    public void ajoutThermostat(){

    }
}
