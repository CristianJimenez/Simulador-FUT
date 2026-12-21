/*
Enum con goles y asistencias base por posición
*/
package modelo;
/**
 *
 * @author crist
 */
public enum Posicion {
    DELANTERO(20, 7),
    MEDIOCENTRO(7, 12),
    DEFENSA(2, 3);

    private final int golesBase;
    private final int asistenciasBase;

    Posicion(int golesBase, int asistenciasBase) {
        this.golesBase = golesBase;
        this.asistenciasBase = asistenciasBase;
    }

    public int getGolesBase() { return golesBase; }
    public int getAsistenciasBase() { return asistenciasBase; }
}
