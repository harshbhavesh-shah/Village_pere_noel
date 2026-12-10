package village;

import _systeme.Couleur;
import batiments.Batiment;
import batiments.Exterieur;
import personnages.Personnage;

public final class PereNoel {

    private static final PereNoel SINGLE_INSTANCE= new PereNoel();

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
        return SINGLE_INSTANCE;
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
     * @param building le bâtiment à examiner
     * @return la description du bâtiment et de ses personnages
     */
    public String examineBuilding(Batiment building){
        return building.getStats();
    }

    /**
     * Demande l’entretien d’un bâtiment.
     *
     * @param building le bâtiment à entretenir
     * @return un message indiquant si le bâtiment a été nettoyé
     */
    public String requestCleaning(Batiment building){
        if (building instanceof Exterieur){
            return "L'extérieur ne peut pas se nettoyer !";
        }
        if (building.getCleaned()){
            //augmente la propreté par le degréDePropreté suivant dans l'enum
            // et return true si le bâtiment était nettoyé
            return "Le batiment " + building + " a été nettoyé !";
        }
        return "Le batiment " + building + " n'est pas sale ou est vide";
    }

    /**
     * Transfère un personnage d'un bâtiment à un autre, s'il y est admis.
     *
     * @param p le personnage à transférer
     * @param source le bâtiment de départ
     * @param destination le bâtiment d'arrivée
     */
    public void transferCharacter(Personnage p, Batiment source, Batiment destination) {
        if (destination.canAccept(p)) {
            source.removeCharacter(p);
            destination.join(p);
        } else {
            System.out.println(destination + " : access interdit pour " + p);
        }
    }
}
