package ecole;

public class Etudiant extends Personne {

    private String matricule;
    private double[] notes;
    private int nbNotes;

    public Etudiant(String nom, String prenom, String email, String matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[10];
        this.nbNotes = 0;
    }

    public String getMatricule() { 
    	return matricule; }

    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;} 
        else {
            System.out.println("Impossible d'ajouter la note car le tableau est plein.");}
    }

    public double calculerMoyenne() {
        if (nbNotes == 0) {
            return 0;}
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme = somme + notes[i];}
        return somme/nbNotes;}

    @Override
    public String getRole() {
        return "Étudiant";
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule: " + matricule);
        System.out.println("Moyenne: " + String.format("%.2f", calculerMoyenne()));
    }
}