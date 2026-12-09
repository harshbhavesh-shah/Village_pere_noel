package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;
import personnages.PeutSeDivertir;

public class AireDeJeu extends Batiment{
    /**
     * Construit une aire de jeu.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public AireDeJeu(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
    }

    /**
     * Fait se divertir les occupants qui le peuvent et agir les êtres fantastiques.
     */
    @Override
    public void executerActivites() {
        for (Personnage personnage : getPersonnages()){
            if (personnage instanceof PeutSeDivertir persoDivertissable){
                persoDivertissable.seDivertir();
            }
            if (personnage instanceof EtreFantastique persoFantastique){
                persoFantastique.etreFantastique();
            }
        }
    }
}
