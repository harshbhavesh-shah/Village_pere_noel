package support;

import batiments.Batiment;
import personnages.Personnage;

public final class Peuplement {

    private Peuplement() {
    }

    /** Place des personnages dans un bâtiment sans passer par les règles d'accès. */
    public static <B extends Batiment> B installer(B batiment, Personnage... personnages) {
        for (Personnage personnage : personnages) {
            batiment.getPersonnages().add(personnage);
            personnage.setBatiment(batiment);
        }
        return batiment;
    }

    /** Configure la catégorie et les types autorisés d'un bâtiment. */
    @SafeVarargs
    public static <B extends Batiment> B ouvrir(B batiment, Class<? extends Personnage> categorie,
                                                Class<? extends Personnage>... types) {
        batiment.setCategorieAutorise(categorie);
        batiment.setTypesAutorise(types);
        return batiment;
    }
}
