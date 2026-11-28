package village;

import batiments.Batiment;
import personnages.Personnage;

public final class PereNoel {

    private static final PereNoel SINGLE_INSTANCE_PERE_NOEL= new PereNoel();

    private PereNoel(){
    }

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


//    /** Examine un bâtiment (en affichant les caractéristiques du bâtiment ainsi ses personnages).
//     * @param batiment
//     * @return String
//     */
    public String examinerBatiment(Batiment batiment){
        StringBuilder sb = new StringBuilder();
        sb.append("Batiment ").append(batiment.getClass().getSimpleName());
        sb.append(batiment.toString());
        sb.append(batiment.getPersonnages());
        return sb.toString();
    }

//    /** Demande l’entretien d’un bâtiment.
//     * @param batiment
//     * @return String
//     */
    public String demanderEntretien(Batiment batiment){
        System.out.printf("Il faut entretenir le batiment " + batiment + " svp!");
        if (batiment.seEntretenir()){
            //augmente la propreté par le degréDePropreté suivant dans l'enum
            // et return true si le bâtiment était nettoyé
            return "Le batiment " + batiment + " ete netoyyer :)";
        }
        return "Le batiment " + batiment + " n'est pas sale ou est vide";
    }

    public void transfererPersonnage(Personnage p, Batiment source, Batiment destination) {
        if (destination.peutAccueillir(p)) {
            source.retirerPersonnage(p);
            destination.rejoindre(p);
        } else {
            System.out.println(destination + " : access interdit pour " + p);
        }
    }
}
