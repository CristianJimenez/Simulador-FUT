
package modelo;

/**
 *
 * @author crist
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import excepciones.DatoFueraDeRangoException;

public class CatalogoClubes {

    private static CatalogoClubes instancia;

    private final List<Club> clubes = new ArrayList<>();

    private CatalogoClubes() {
        try {
            clubes.add(new Club("Paris Saint Germain", "PSG", 95, 4));
            clubes.add(new Club("Arsenal FC", "ARS", 94, 4));
            clubes.add(new Club("FC Barcelona", "BAR", 92, 5));
            clubes.add(new Club("Bayern Munich", "BAY", 93, 4));
            clubes.add(new Club("Real Madrid", "RMA", 91, 5));
            clubes.add(new Club("Inter Milan", "INT", 88, 7));
            clubes.add(new Club("Manchester City", "MCI", 89, 6));
            clubes.add(new Club("Liverpool FC", "LFC", 89, 6));
            clubes.add(new Club("Borussia Dortmund", "BOR", 86, 8));
            clubes.add(new Club("Chelsea", "CHE", 85, 8));
            clubes.add(new Club("Napoli", "NAP", 83, 9));
            clubes.add(new Club("Benfica", "BEN", 83, 9));
            clubes.add(new Club("Atlético de Madrid", "ATM", 88, 5));
            clubes.add(new Club("AC Milan", "ACM", 82, 9));
            clubes.add(new Club("Manchester United", "MUN", 80, 10));
            clubes.add(new Club("Juventus", "JUV", 80, 10));
        } catch (DatoFueraDeRangoException e) {
            throw new IllegalStateException("Los datos de los clubes son incorrectos", e);
        }
    }

    public static CatalogoClubes getInstancia() {
        if (instancia == null) {
            instancia = new CatalogoClubes();
        }
        return instancia;
    }

    public List<Club> getClubes() {
        return Collections.unmodifiableList(clubes);
    }

    /** Devuelve 'cantidad' clubes distintos al azar, sin incluir 'excluido' (puede ser null). */
    public List<Club> ofertasAleatorias(Club excluido, int cantidad) {
        List<Club> candidatos = new ArrayList<>(clubes);
        candidatos.remove(excluido);
        Collections.shuffle(candidatos);
        return new ArrayList<>(candidatos.subList(0, cantidad));
    }
}
