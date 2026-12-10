package support;

import batiments.Building;
import personnages.Character;

public final class Peuplement {

    private Peuplement() {
    }

    /** Place des personnages dans un bâtiment sans passer par les règles d'accès. */
    public static <B extends Building> B installer(B building, Character... characters) {
        for (Character character : characters) {
            building.getCharacters().add(character);
            character.setBuilding(building);
        }
        return building;
    }

    /** Configure la catégorie et les types autorisés d'un bâtiment. */
    @SafeVarargs
    public static <B extends Building> B ouvrir(B building, Class<? extends Character> categorie,
                                                Class<? extends Character>... types) {
        building.setAllowedCategory(categorie);
        building.setAllowedTypes(types);
        return building;
    }
}
