package meutes;

public class Hurlement {
    private TypeHurlement type;
    private Lycanthrope hurleur, cible;
    private final boolean reponse;
    public Hurlement(TypeHurlement type, Lycanthrope hurleur, Lycanthrope cible, boolean reponse){
        this.type = type;
        this.hurleur = hurleur;
        this.cible = cible;
        this.reponse = reponse;
    }
    public TypeHurlement getType() {return type;}
    public Lycanthrope getHurleur() {return hurleur;}
    public Lycanthrope getCible() {return cible;}
    public boolean getReponce() {return reponse;}

    public void caracHurlement(){
        System.out.println(hurleur.getName() + " : a fait un hurlement de type : " + getType());
    }
}
