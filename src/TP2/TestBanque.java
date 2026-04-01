package TP2;

public class TestBanque {

    public static void main(String[] args) {

        Banque b = new Banque("MarocBank",1500);

        CompteBancaire c1 = new CompteBancaire("Ali",2000,500);
        CompteBancaire c2 = new CompteBancaire("Sara",3000,400);
        CompteBancaire c3 = new CompteBancaire("Youssef",1500,300);

        b.ajouterCompte(c1);
        b.ajouterCompte(c2);
        b.ajouterCompte(c3);

        c1.deposer(500);
        c1.retirer(200);

        c2.virementVers(c3,400);

        b.afficherTous();

        System.out.println("Solde c2 avec intérêts : " + c2.calculerSoldeAvecInterets());
        System.out.println("Solde c2 avec bonus : " + c2.calculerSoldeAvecInterets(0.015));

        System.out.println("Nombre total de comptes : " + CompteBancaire.getNbComptes());
        System.out.println("Taux intérêt annuel : " + CompteBancaire.getTauxInteretAnnuel());

    }
}