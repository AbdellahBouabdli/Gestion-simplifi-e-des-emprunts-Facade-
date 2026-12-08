import java.util.Set;

class ServiceAdherent {
    private final Set<Integer> adherentsInscrits = Set.of(1, 2);

    boolean verifierAdherent(int idAdherent) {
        return adherentsInscrits.contains(idAdherent);
    }
}
