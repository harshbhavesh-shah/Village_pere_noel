package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;

public class Exterieur extends Batiment {
    /**
     * Construit une école.
     *
     * @param superficie la superficie du bâtiment
     * @param capacite le nombre maximal de personnages accueillis
     */
    public Exterieur(int superficie, int capacite) {
        super(superficie, capacite, Proprete.bon);
    }

    /**
     * Vide, aucune action spéciale à executer à l'extérieur
     */
    @Override
    public void executerActivites() {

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
        sb.append(String.format("\n    Capacité : %d/%d", this.getPersonnages().size(), this.getCapacite()));
        sb.append("\n--Personnage présents");
        int i = 0;
        for(Personnage p : this.getPersonnages()){
            sb.append(String.format("\n    %d) %s (%s, %d ans, %s) - Fatigue = %d - Faim = %d - Magie = %d",i, p, p.getNom(), p.getAge(), p.getSexe(), p.getFatigue(), p.getFaim(), p.getMagie()));
            i++;
        }
        return sb.toString();
    }
}
