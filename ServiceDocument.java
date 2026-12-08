import java.util.HashMap;
import java.util.Map;

class ServiceDocument {
    private final Map<Integer, Integer> stock = new HashMap<>(Map.of(101, 1, 102, 0));

    boolean estDisponible(int idDocument) {
        return stock.getOrDefault(idDocument, 0) > 0;
    }

    void retirerDuStock(int idDocument) {
        stock.computeIfPresent(idDocument, (id, quantite) -> quantite - 1);
    }

    void remettreEnStock(int idDocument) {
        stock.computeIfPresent(idDocument, (id, quantite) -> quantite + 1);
    }
}
