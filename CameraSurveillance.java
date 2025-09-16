package Prog.Avan;

public class CameraSurveillance extends ObjetConnecte implements Allumable, ConsommationElectrique {
    private boolean allume = false;
    private int id_camera;

    public int getId_camera() {
        return id_camera;
    }

    @Override
    public void allumer() {
        allume = true;
        System.out.println("Caméra activée.");
    }

    @Override
    public void eteindre() {
        allume = false;
        System.out.println("Caméra désactivée.");
    }

    @Override
    public boolean estAllume() {
        return allume;
    }

    @Override
    public double getConsommationActuelle() {
        return 1;
    }
}