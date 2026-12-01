public class Conditions {
    public static void main(String[] args) {
        int age = 20;
        boolean inscrit = true;
        boolean boursier = false;

        boolean majeurEtInscrit = (age >= 18) && inscrit;
        boolean inscritOuBoursier = inscrit || boursier;
        boolean nonInscrit = !inscrit;
        boolean majeurInscritNonBoursier = (age >= 18) && inscrit && !boursier;

        System.out.println("--- Opérateurs logiques ---");
        System.out.println("Âge : " + age + ", Inscrit : " + inscrit + ", Boursier : " + boursier);
        System.out.println("1. L'étudiant est majeur et inscrit         : " + majeurEtInscrit);
        System.out.println("2. L'étudiant est inscrit ou boursier       : " + inscritOuBoursier);
        System.out.println("3. L'étudiant n'est pas inscrit             : " + nonInscrit);
        System.out.println("4. L'étudiant est majeur, inscrit et non boursier : " + majeurInscritNonBoursier);
    }
}
