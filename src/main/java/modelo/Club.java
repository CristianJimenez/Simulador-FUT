
package modelo;

import excepciones.DatoFueraDeRangoException;

/**
 *
 * @author crist
 */
public class Club {

    public static final int PODER_MIN = 80;
    public static final int PODER_MAX = 95;
    public static final int CONFORT_MIN = 1;
    public static final int CONFORT_MAX = 10;

    // Valores fijos del "jugador imaginario" de los rivales
    private static final int NIVEL_RIVAL = 80;
    private static final int FORMA_RIVAL = 50;

    private final String nombre;
    private final String siglas;
    private final int poder;
    private final int confort;

    public Club(String nombre, String siglas, int poder, int confort)
            throws DatoFueraDeRangoException {
        if (poder < PODER_MIN || poder > PODER_MAX) {
            throw new DatoFueraDeRangoException(
                    "El poder del club debe estar entre " + PODER_MIN + " y " + PODER_MAX + ".");
        }
        if (confort < CONFORT_MIN || confort > CONFORT_MAX) {
            throw new DatoFueraDeRangoException(
                    "El confort del club debe estar entre " + CONFORT_MIN + " y " + CONFORT_MAX + ".");
        }
        this.nombre = nombre;
        this.siglas = siglas;
        this.poder = poder;
        this.confort = confort;
    }

    public String getNombre() { return nombre; }
    public String getSiglas() { return siglas; }
    public int getPoder() { return poder; }
    public int getConfort() { return confort; }

    /** Puntuación base como rival: R = 0,70·P + 0,15·N + 0,05·F + 0,10·(confort·10).
     * @return  */
    public double getPuntuacionBase() {
        return 0.70 * poder + 0.15 * NIVEL_RIVAL + 0.05 * FORMA_RIVAL + 0.10 * (confort * 10);
    }

    @Override
    public String toString() {
        return nombre + " (" + siglas + ")";
    }
}