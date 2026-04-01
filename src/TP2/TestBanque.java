package TP2;

public class TestBanque {

    public static void main(String[] args) {

        Banque b = new Banque("MarocBank", 10);

        CompteBancaire c1 = new CompteBancaire("Ali",2000,500);
        CompteBancaire c2 = new CompteBancaire("Sara",3000,400);

        b.ajouterCompte(c1);
        b.ajouterCompte(c2);

        c1.deposer(500);
        c1.retirer(200);

        b.afficherTous();

    }

}
