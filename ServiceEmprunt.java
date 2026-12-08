import java.util.HashMap;
import java.util.Map;
import java.util.OptionalInt;

class ServiceEmprunt {
    private record Emprunt(int idAdherent, int idDocument) {}

    private final Map<Integer, Emprunt> empruntsActifs = new HashMap<>();
    private int prochainId = 1;

    int enregistrer(int idAdherent, int idDocument) {
        int idEmprunt = prochainId++;
        empruntsActifs.put(idEmprunt, new Emprunt(idAdherent, idDocument));
        return idEmprunt;
    }

    OptionalInt chercherIdEmprunt(int idAdherent, int idDocument) {
        Emprunt recherche = new Emprunt(idAdherent, idDocument);
        return empruntsActifs.entrySet().stream()
                .filter(entree -> entree.getValue().equals(recherche))
                .mapToInt(Map.Entry::getKey)
                .findFirst();
    }

    boolean annuler(int idEmprunt, int idDocument) {
        Emprunt emprunt = empruntsActifs.get(idEmprunt);
        if (emprunt == null || emprunt.idDocument() != idDocument) {
            return false;
        }

        empruntsActifs.remove(idEmprunt);
        return true;
    }
}
