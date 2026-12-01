public class TypeClient {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Erreur : Veuillez fournir un type de client en argument (Standard, Fidele ou Premium).");
            return;
        }

        String type = args[0];
        int tauxRemise;

        switch (type) {
            case "Standard":
                tauxRemise = 0;
                System.out.println("Catégorie       : Client Standard");
                System.out.println("Taux de remise  : " + tauxRemise + " %");
                break;

            case "Fidele":
                tauxRemise = 5;
                System.out.println("Catégorie       : Client Fidèle");
                System.out.println("Taux de remise  : " + tauxRemise + " %");
                break;

            case "Premium":
                tauxRemise = 10;
                System.out.println("Catégorie       : Client Premium");
                System.out.println("Taux de remise  : " + tauxRemise + " %");
                break;

            default:
                System.out.println("Erreur : Catégorie \"" + type + "\" inconnue. Les valeurs autorisées sont : Standard, Fidele, Premium.");
                break;
        }
    }
}
