package support;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class Reflexion {

    private Reflexion() {
    }

    public static Object lire(Object cible, Class<?> declarant, String nomChamp) {
        try {
            Field champ = declarant.getDeclaredField(nomChamp);
            champ.setAccessible(true);
            return champ.get(cible);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Champ inaccessible : " + nomChamp, e);
        }
    }

    public static void appeler(Object cible, String nomMethode) {
        try {
            Method methode = cible.getClass().getDeclaredMethod(nomMethode);
            methode.setAccessible(true);
            methode.invoke(cible);
        } catch (InvocationTargetException e) {
            throw new IllegalStateException("Échec de la méthode : " + nomMethode, e.getCause());
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Méthode inaccessible : " + nomMethode, e);
        }
    }

    public static void appeler(Object cible, String nomMethode, int argument) {
        try {
            Method methode = cible.getClass().getDeclaredMethod(nomMethode, int.class);
            methode.setAccessible(true);
            methode.invoke(cible, argument);
        } catch (InvocationTargetException e) {
            throw new IllegalStateException("Échec de la méthode : " + nomMethode, e.getCause());
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Méthode inaccessible : " + nomMethode, e);
        }
    }
}
