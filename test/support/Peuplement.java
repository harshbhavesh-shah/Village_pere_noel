package support;

import batiments.Building;
import personnages.Personnage;

public final class Peuplement {

    private Peuplement() {
    }

    /** Place des personnages dans un bâtiment sans passer par les règles d'accès. */
    public static <B extends Building> B installer(B building, Personnage... characters) {
        for (Personnage character : characters) {
            building.getCharacters().add(character);
            character.setBuilding(building);
        }
        return building;
    }

    /** Configure la catégorie et les types autorisés d'un bâtiment. */
    @SafeVarargs
    public static <B extends Building> B ouvrir(B building, Class<? extends Personnage> categorie,
                                                Class<? extends Personnage>... types) {
        building.setAllowedCategory(categorie);
        building.setAllowedTypes(types);
        return building;
    }
}
