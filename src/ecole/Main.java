package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant(
            "salah", "Ben ali",
            "salah@gmail.com", "E001"
        );

        Etudiant e2 = new Etudiant(
            "jamila", "allala",
            "jamila@gmail.com", "E002"
        );

        e1.ajouterNote(5);
        e1.ajouterNote(7);
        e1.ajouterNote(13);

        e2.ajouterNote(20);
        e2.ajouterNote(17);
        e2.ajouterNote(19);

        Enseignant ens1 = new Enseignant(
            "mourad", "salah",
            "mourad@gmail.com",
            "Informatique", 20
        );

        Enseignant ens2 = new Enseignant(
            "sofia", "sbai",
            "sofia@gmail.com",
            "sport", 18
        );

        Personne[] personnes = {
            e1, e2, ens1, ens2
        };

        for (int i = 0; i < personnes.length; i++) {

            System.out.println("----------------------");

            personnes[i].afficherInfos();
        }
    }
}
