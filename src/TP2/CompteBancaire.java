package TP2;



public class CompteBancaire {

    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

    public CompteBancaire(String titulaire,double solde,double decouvertAutorise){

        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;

    }

    public void deposer(double montant){

        if(montant>0){
            solde += montant;
        }else{
            System.out.println("Montant de dépôt invalide.");
        }

    }

    public void retirer(double montant){

        if(montant>0 && solde + decouvertAutorise >= montant){
            solde -= montant;
        }else{
            System.out.println("Retrait refusé.");
        }

    }

    public void virementVers(CompteBancaire autre,double montant){

        if(montant>0 && solde >= montant){

            this.retirer(montant);
            autre.deposer(montant);

        }else{
            System.out.println("Virement impossible.");
        }

    }

    public double calculerSoldeAvecInterets(){

        return solde + solde * tauxInteretAnnuel;

    }

    public double calculerSoldeAvecInterets(double bonus){

        return solde + solde * (tauxInteretAnnuel + bonus);

    }

    public static int getNbComptes(){
        return nbComptes;
    }

    public static double getTauxInteretAnnuel(){
        return tauxInteretAnnuel;
    }

    public void afficher(){

        System.out.println("Numero : " + numero);
        System.out.println("Titulaire : " + titulaire);
        System.out.println("Solde : " + solde);
        System.out.println("-------------------");

    }

}