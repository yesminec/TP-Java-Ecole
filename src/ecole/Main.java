package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Chaaba", "Yesmine", "yesmine.chaaba@gmail.com", "ET001");
        e1.ajouterNote(13);
        e1.ajouterNote(16.5);
        e1.ajouterNote(18);

        Etudiant e2 = new Etudiant("Trabelsi", "Asma", "asma.trabelsi@gmail.com", "ET002");
        e2.ajouterNote(10);
        e2.ajouterNote(13);

        Enseignant p1 = new Enseignant("Ben Ali", "Leila", "leila.gharbi@gmail.com", "Java", 120);
        Enseignant p2 = new Enseignant("Abdeli", "Ahmed", "ahmed.mansour@gmail.com", "Bases de données", 90);

        Personne[] personnes = new Personne[4];
        personnes[0] = e1;
        personnes[1] = e2;
        personnes[2] = p1;
        personnes[3] = p2;

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("----------------------");}
        
        Cours java = new Cours("Programmation Java", p1);
        java.inscrire(e1);
        java.inscrire(e2);
        java.afficherMeilleurEtudiant();
    }
}
