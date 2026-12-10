package village;

import _systeme.Couleur;
import batiments.Batiment;
import batiments.Exterieur;
import personnages.Personnage;

public final class PereNoel {

    private static final PereNoel SINGLE_INSTANCE_PERE_NOEL= new PereNoel();

    /**
     * Constructeur privé : il n'existe qu'un seul Père Noël.
     */
    private PereNoel(){
    }

    /**
     * Donne l'unique instance du Père Noël.
     *
     * @return le Père Noël
     */
    public static PereNoel getInstance() {
        return SINGLE_INSTANCE_PERE_NOEL;
    }
    
//    private static village.PereNoel single_instance_pere = null;
//
//    public static synchronized village.PereNoel getInstance(){
//        if(single_instance_pere == null){
//            single_instance_pere = new village.PereNoel();
//        }
//        return single_instance_pere;
//    }


    /**
     * Examine un bâtiment (en affichant les caractéristiques du bâtiment ainsi ses personnages).
     *
     * @param batiment le bâtiment à examiner
     * @return la description du bâtiment et de ses personnages
     */
    public String examinerBatiment(Batiment batiment){
        return batiment.getStats();
    }

    /**
     * Demande l’entretien d’un bâtiment.
     *
     * @param batiment le bâtiment à entretenir
     * @return un message indiquant si le bâtiment a été nettoyé
     */
    public String demanderEntretien(Batiment batiment){
        if (batiment instanceof Exterieur){
            return "L'extérieur ne peut pas se nettoyer !";
        }
        if (batiment.seEntretenir()){
            //augmente la propreté par le degréDePropreté suivant dans l'enum
            // et return true si le bâtiment était nettoyé
            return "Le batiment " + batiment + " a été nettoyé !";
        }
        return "Le batiment " + batiment + " n'est pas sale ou est vide";
    }

    /**
     * Transfère un personnage d'un bâtiment à un autre, s'il y est admis.
     *
     * @param p le personnage à transférer
     * @param source le bâtiment de départ
     * @param destination le bâtiment d'arrivée
     */
    public void transfererPersonnage(Personnage p, Batiment source, Batiment destination) {
        if (destination.peutAccueillir(p)) {
            source.retirerPersonnage(p);
            destination.rejoindre(p);
        } else {
            System.out.println(destination + " : access interdit pour " + p);
        }
    }
}
