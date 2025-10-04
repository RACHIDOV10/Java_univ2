package entities;


public class Bibliotheque {
    private Document[] documents;
    private int nbDocuments;

    public Bibliotheque(int capacite) {
        documents = new Document[capacite];
        nbDocuments = 0;
    }

    public boolean ajouter(Document doc) {
        if (nbDocuments < documents.length) {
            documents[nbDocuments++] = doc;
            return true;
        }
        return false;
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumEnreg() == doc.getNumEnreg()) {
                documents[i] = documents[nbDocuments - 1]; // remplacer par le dernier
                documents[nbDocuments - 1] = null;
                nbDocuments--;
                return true;
            }
        }
        return false;
    }

    public Document document(int numEnreg) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumEnreg() == numEnreg) {
                return documents[i];
            }
        }
        return null;
    }

    public void afficherDocuments() {
        System.out.println("Bibliothèque contient " + nbDocuments + " documents :");
        for (int i = 0; i < nbDocuments; i++) {
            System.out.println(" - " + documents[i]);
        }
    }

    public void afficherAuteurs() {
        System.out.println("Auteurs dans la bibliothèque :");
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i] instanceof Livre) {
                System.out.println(" - " + ((Livre) documents[i]).getAuteur());
            }
        }
    }
}
