public class Gestionfacture {
    public static void main(String[] args) {
        int prix = Integer.parseInt(args[1]);
        int quantité = Integer.parseInt(args[2]);
        int sommeT = quantité * prix;
        System.out.println("Le produit est : " + args[0] + "\nSon prix unitaire est : " + prix + "\nSa quantité est : " + quantité + "\nLe prix total est : " + sommeT);
    }
}
