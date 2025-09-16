package Prog.Avan;

public class LampeConnectee extends ObjetConnecte implements Allumable, ConsommationElectrique {
    private boolean allume = false;
    private int id_lampe;

    public int getId_lampe() {
        return id_lampe;
    }

    @Override
    public void allumer() {
        allume = true;
        System.out.println("Lampe allumée.");
    }

    @Override
    public void eteindre() {
        allume = false;
        System.out.println("Lampe éteinte.");
    }

    @Override
    public boolean estAllume() {
        return allume;
    }

    @Override
    public double getConsommationActuelle() {
        return allume ? 9.5 : 0;
    }


}
