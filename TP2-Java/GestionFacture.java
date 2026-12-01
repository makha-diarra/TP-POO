public class GestionFacture {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Erreur : Nombre d'arguments invalide.");
            System.out.println("Utilisation : java GestionFacture <produit> <prixUnitaire> <quantite> <typeClient>");
            return;
        }

        String produit = args[0];
        double prixUnitaire = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = args[3];

        if (prixUnitaire <= 0) {
            System.out.println("Erreur : Le prix unitaire (" + prixUnitaire + ") doit être strictement positif.");
            return;
        }

        if (quantite <= 0) {
            System.out.println("Erreur : La quantité (" + quantite + ") doit être strictement positive.");
            return;
        }

        if (!typeClient.equals("Standard") && !typeClient.equals("Fidele") && !typeClient.equals("Premium")) {
            System.out.println("Erreur : Type de client \"" + typeClient + "\" inconnu. Valeurs autorisées : Standard, Fidele, Premium.");
            return;
        }

        double montantInitial = prixUnitaire * quantite;

        int tauxRemiseCommerciale;
        if (montantInitial < 25000) {
            tauxRemiseCommerciale = 0;
        } else if (montantInitial < 50000) {
            tauxRemiseCommerciale = 5;
        } else if (montantInitial < 100000) {
            tauxRemiseCommerciale = 10;
        } else {
            tauxRemiseCommerciale = 15;
        }

        int tauxRemiseClient;
        switch (typeClient) {
            case "Standard":
                tauxRemiseClient = 0;
                break;
            case "Fidele":
                tauxRemiseClient = 5;
                break;
            case "Premium":
                tauxRemiseClient = 10;
                break;
            default:
                tauxRemiseClient = 0;
                break;
        }

        double remiseCommerciale = montantInitial * tauxRemiseCommerciale / 100;
        double remiseSupplementaire = montantInitial * tauxRemiseClient / 100;
        double totalRemises = remiseCommerciale + remiseSupplementaire;
        double montantFinal = montantInitial - totalRemises;

        System.out.println("========== FACTURE ==========");
        System.out.println("Produit               : " + produit);
        System.out.println("Prix unitaire         : " + prixUnitaire + " FCFA");
        System.out.println("Quantité achetée      : " + quantite);
        System.out.println("Type de client        : " + typeClient);
        System.out.println("-----------------------------");
        System.out.println("Montant initial       : " + montantInitial + " FCFA");
        System.out.println("Remise commerciale    : " + tauxRemiseCommerciale + " % (" + remiseCommerciale + " FCFA)");
        System.out.println("Remise supplémentaire : " + tauxRemiseClient + " % (" + remiseSupplementaire + " FCFA)");
        System.out.println("Total des remises     : " + totalRemises + " FCFA");
        System.out.println("Montant final à payer : " + montantFinal + " FCFA");
        System.out.println("=============================");
    }
}
