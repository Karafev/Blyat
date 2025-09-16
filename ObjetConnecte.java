package Prog.Avan;

public abstract class ObjetConnecte implements Connectable {


    private String wifiSSID;
    private boolean connecte;


    @Override
    public void connecter(String wifiSSID) {
        this.connecte = true;
        this.wifiSSID = wifiSSID;

    }

    @Override
    public void deconnecter() {
        this.connecte = false;
        this.wifiSSID = null;

    }

    @Override
    public boolean estConnecte() {
        return connecte;
    }

    @Override
    public String getReseauConnecte() {
        return wifiSSID;
    }


}
