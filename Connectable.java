package Prog.Avan;

public interface Connectable {
    void connecter(String wifiSSID);
    void deconnecter();
    boolean estConnecte();
    String getReseauConnecte();
}