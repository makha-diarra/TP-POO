public class ResultatEtudiant {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Erreur : Veuillez fournir la moyenne en argument.");
            return;
        }

        double moyenne = Double.parseDouble(args[0]);

        if (moyenne < 0 || moyenne > 20) {
            System.out.println("Erreur : La moyenne saisie (" + moyenne + ") est invalide. Elle doit être comprise entre 0 et 20.");
            return;
        }

        String resultat;
        if (moyenne >= 10) {
            resultat = "Admis";
        } else {
            resultat = "Ajourné";
        }

        String mention;
        if (moyenne < 10) {
            mention = "Ajourné";
        } else if (moyenne < 12) {
            mention = "Passable";
        } else if (moyenne < 14) {
            mention = "Assez bien";
        } else if (moyenne < 16) {
            mention = "Bien";
        } else {
            mention = "Très bien";
        }

        System.out.println("Moyenne  : " + moyenne);
        System.out.println("Résultat : " + resultat);
        System.out.println("Mention  : " + mention);
    }
}
