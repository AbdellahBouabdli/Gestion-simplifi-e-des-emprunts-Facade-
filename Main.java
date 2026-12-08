public class Main {
    public static void main(String[] args) {
        FacadeMediatheque mediatheque = new FacadeMediatheque();
        int idAdherent = 1;
        int idAutreAdherent = 2;
        int idAdherentInvalide = 99;
        int idDocument = 101;
        int idDocumentIndisponible = 102;

        verifier(!mediatheque.emprunterDocument(idAdherentInvalide, idDocument)
                        && mediatheque.chercherIdEmprunt(idAdherentInvalide, idDocument).isEmpty(),
                "Un adhérent invalide ne peut pas créer d’emprunt.");
        verifier(!mediatheque.emprunterDocument(idAdherent, idDocumentIndisponible)
                        && mediatheque.chercherIdEmprunt(idAdherent, idDocumentIndisponible).isEmpty(),
                "Un document indisponible ne peut pas être emprunté.");
        verifier(mediatheque.emprunterDocument(idAdherent, idDocument),
                "Un adhérent inscrit peut emprunter un document disponible.");

        int idEmprunt = mediatheque.chercherIdEmprunt(idAdherent, idDocument).orElseThrow();
        verifier(!mediatheque.emprunterDocument(idAutreAdherent, idDocument),
                "Le document emprunté est retiré du stock.");
        verifier(!mediatheque.retournerDocument(idEmprunt, idDocumentIndisponible),
                "Un retour avec le mauvais document est refusé.");
        verifier(mediatheque.retournerDocument(idEmprunt, idDocument)
                        && mediatheque.chercherIdEmprunt(idAdherent, idDocument).isEmpty(),
                "Le retour clôture l’emprunt.");
        verifier(!mediatheque.retournerDocument(idEmprunt, idDocument),
                "Un deuxième retour du même emprunt est refusé.");
        verifier(mediatheque.emprunterDocument(idAutreAdherent, idDocument),
                "Le document retourné peut être emprunté de nouveau.");
        verifier(!mediatheque.emprunterDocument(idAdherent, idDocument),
                "Le retour a remis un seul exemplaire en stock.");
    }

    private static void verifier(boolean resultat, String scenario) {
        if (!resultat) {
            throw new AssertionError(scenario);
        }
        System.out.println("[OK] " + scenario);
    }
}
