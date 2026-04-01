package TP2;

public class CompteBancaire {

    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

    public CompteBancaire() {
        nbComptes++;
        numero = nbComptes;
        titulaire = "Inconnu";
        solde = 0;
        decouvertAutorise = 0;
    }

    public CompteBancaire(String titulaire, double solde, double decouvertAutorise){
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
    }

    public void deposer(double montant){
        if(montant > 0){
            solde += montant;
        } else {
            System.out.println("Montant invalide");
        }
    }

    public void retirer(double montant){
        if(montant > 0 && solde + decouvertAutorise >= montant){
            solde -= montant;
        } else {
            System.out.println("Retrait refusé");
        }
    }

    public void afficher(){
        System.out.println("Numero: " + numero);
        System.out.println("Titulaire: " + titulaire);
        System.out.println("Solde: " + solde);
    }

}
