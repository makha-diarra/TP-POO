public class InformationsEtudiant {
   public static void main(String[] args) {
    String nom = "Sy";
    String prenom = "Katim";
    int age = 20;
    boolean statut = true;
    char prem_lettre = prenom.charAt(0);
    double moyenne = 13;

    System.out.println("L\'etudiant s'appelle " + prenom + " "+ nom + ", il est âgé de " + age +"ans" + "\n " + "Inscrit : " + statut + " et sa moyenne est de " + moyenne);
   } 
}
