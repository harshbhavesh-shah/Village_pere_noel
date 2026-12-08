package support;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class Console {

    private Console() {
    }

    /** Exécute l'action et renvoie ce qu'elle a affiché sur la sortie standard. */
    public static String capturer(Runnable action) {
        PrintStream sortieOriginale = System.out;
        ByteArrayOutputStream tampon = new ByteArrayOutputStream();
        System.setOut(new PrintStream(tampon, true, StandardCharsets.UTF_8));
        try {
            action.run();
        } finally {
            System.setOut(sortieOriginale);
        }
        return tampon.toString(StandardCharsets.UTF_8);
    }
}
