/*
Su constructor es privado: solo se crea con Jugador.Builder. 
Edad y nivel iniciales salen del tipo, no los elige el usuario. 
Contiene también los contadores (títulos, goles...) que se irán actualizando.
*/
package modelo;
import excepciones.DatosIncompletosException;
import excepciones.DorsalInvalidoException;
/**
 *
 * @author crist
 */
public class Jugador {

    public static final int DORSAL_MIN = 1;
    public static final int DORSAL_MAX = 27;

    private final String nombre;
    private final int dorsal;
    private final TipoJugador tipo;
    private final Posicion posicion;
    private int edad;
    private int nivel;
    private int titulos;
    private int goles;
    private int asistencias;
    private int partidosJugados;
    
    private Club club;
    private int temporadasEnClub;

    private Jugador(Builder b) {
        this.nombre = b.nombre;
        this.dorsal = b.dorsal;
        this.tipo = b.tipo;
        this.posicion = b.posicion;
        this.edad = b.tipo.getEdadInicial();
        this.nivel = b.tipo.getNivelInicial();
        
        this.club = b.club;
        
    }

    public String getNombre() { return nombre; }
    public int getDorsal() { return dorsal; }
    public TipoJugador getTipo() { return tipo; }
    public Posicion getPosicion() { return posicion; }
    public int getEdad() { return edad; }
    public int getNivel() { return nivel; }
    public int getTitulos() { return titulos; }
    public int getGoles() { return goles; }
    public int getAsistencias() { return asistencias; }
    public int getPartidosJugados() { return partidosJugados; }

    public Club getClub() { return club; }
    public int getTemporadasEnClub() { return temporadasEnClub; }
    
    
    public void cambiarClub(Club nuevo) {
        this.club = nuevo;
        this.temporadasEnClub = 0;
    }

  
    
    public static class Builder {
        private String nombre;
        private Integer dorsal;
        private TipoJugador tipo;
        private Posicion posicion;
        
        private Club club;

        public Builder nombre(String nombre) { this.nombre = nombre; return this; }
        public Builder dorsal(int dorsal) { this.dorsal = dorsal; return this; }
        public Builder tipo(TipoJugador tipo) { this.tipo = tipo; return this; }
        public Builder posicion(Posicion posicion) { this.posicion = posicion; return this; }

        public Builder club(Club club) { this.club = club; return this; }
        
        public Jugador build() throws DatosIncompletosException, DorsalInvalidoException {
            if (nombre == null || nombre.isBlank() || dorsal == null
                    || tipo == null || posicion == null || club == null) {
                throw new DatosIncompletosException("Faltan datos: nombre, dorsal, tipo, posición y club son obligatorios.");
            }
            if (dorsal < DORSAL_MIN || dorsal > DORSAL_MAX) {
                throw new DorsalInvalidoException("El dorsal debe estar entre " + DORSAL_MIN + " y " + DORSAL_MAX + ".");
            }
            return new Jugador(this);
        }
    }
}