package ecole;

public class Cours{

    private String intitule;
    private Enseignant responsable;
    private Etudiant[] inscrits;
    private int nbInscrits;

    public Cours(String intitule, Enseignant responsable) {
        this.intitule = intitule;
        this.responsable = responsable;
        this.inscrits = new Etudiant[30];
        this.nbInscrits = 0;}

    public void inscrire(Etudiant e) {
        if (nbInscrits < inscrits.length) {
            inscrits[nbInscrits] = e;
            nbInscrits++;} 
        else {
            System.out.println("Le cours est complet.");}}

    public void afficherMeilleurEtudiant() {
        if (nbInscrits == 0) {
            System.out.println("Aucun étudiant inscrit au cours " + intitule);
            return;
        }
        Etudiant meilleur = inscrits[0];
        for (int i = 1; i < nbInscrits; i++) {
            if (inscrits[i].calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = inscrits[i];}
        }
        System.out.println("Cours : " + intitule + " (responsable : "+ responsable.getPrenom() + " " + responsable.getNom() + ")");
        System.out.println("Meilleur étudiant : " + meilleur.getPrenom() + " " + meilleur.getNom()+ " avec une moyenne de " + String.format("%.2f", meilleur.calculerMoyenne()));
    }
}
