package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;

public class Exterieur extends Batiment {
    /**
     * Construit une école.
     *
     * @param area la superficie du bâtiment
     * @param capacity le nombre maximal de personnages accueillis
     */
    public Exterieur(int area, int capacity) {
        super(area, capacity, Proprete.bon);
    }

    /**
     * Vide, aucune action spéciale à executer à l'extérieur
     */
    @Override
    public void runActivities() {

    }

    /**
     * Renvoie une chaine de caractère avec les statistiques concernant l'extérieur : Nom, Capacité, Liste des personnages
     *
     * @return (String) La chaine de caractère
     */
    @Override
    public String getStats(){
        StringBuilder sb = new StringBuilder("\n");
        sb.append(this);
        sb.append("\n--Propriétés");
        sb.append(String.format("\n    Capacité : %d/%d", this.getCharacters().size(), this.getCapacity()));
        sb.append("\n--Personnage présents");
        int i = 0;
        for(Personnage p : this.getCharacters()){
            sb.append(String.format("\n    %d) %s (%s, %d ans, %s) - Fatigue = %d - Faim = %d - Magie = %d",i, p, p.getName(), p.getAge(), p.getSex(), p.getFatigue(), p.getHunger(), p.getMagic()));
            i++;
        }
        return sb.toString();
    }
}
