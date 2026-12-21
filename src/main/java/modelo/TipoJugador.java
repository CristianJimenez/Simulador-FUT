/*
Enum con los tres tipos. 
Es el único sitio donde cambiar edades, niveles o temporadas.
*/
package modelo;

/**
 *
 * @author crist
 */
public enum TipoJugador {
    CANTERANO(21, 70, 9),
    ASENTADO(25, 83, 5),
    ESTRELLA(27, 85, 3);

    private final int edadInicial;
    private final int nivelInicial;
    private final int temporadas;

    TipoJugador(int edadInicial, int nivelInicial, int temporadas) {
        this.edadInicial = edadInicial;
        this.nivelInicial = nivelInicial;
        this.temporadas = temporadas;
    }

    public int getEdadInicial() { return edadInicial; }
    public int getNivelInicial() { return nivelInicial; }
    public int getTemporadas() { return temporadas; }
}

