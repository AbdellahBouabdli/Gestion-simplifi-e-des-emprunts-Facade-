import java.util.OptionalInt;

public class FacadeMediatheque {
    private final ServiceAdherent serviceAdherent = new ServiceAdherent();
    private final ServiceDocument serviceDocument = new ServiceDocument();
    private final ServiceEmprunt serviceEmprunt = new ServiceEmprunt();
    private final ServiceNotification serviceNotification = new ServiceNotification();

    public synchronized boolean emprunterDocument(int idAdherent, int idDocument) {
        if (!serviceAdherent.verifierAdherent(idAdherent)
                || !serviceDocument.estDisponible(idDocument)) {
            return false;
        }

        int idEmprunt = serviceEmprunt.enregistrer(idAdherent, idDocument);
        serviceDocument.retirerDuStock(idDocument);
        serviceNotification.envoyer("Emprunt " + idEmprunt + " confirmé pour le document " + idDocument + ".");
        return true;
    }

    public synchronized OptionalInt chercherIdEmprunt(int idAdherent, int idDocument) {
        return serviceEmprunt.chercherIdEmprunt(idAdherent, idDocument);
    }

    public synchronized boolean retournerDocument(int idEmprunt, int idDocument) {
        if (!serviceEmprunt.annuler(idEmprunt, idDocument)) {
            return false;
        }

        serviceDocument.remettreEnStock(idDocument);
        serviceNotification.envoyer("Retour du document " + idDocument + " confirmé pour l’emprunt " + idEmprunt + ".");
        return true;
    }
}
