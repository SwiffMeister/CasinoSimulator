22package com.casinosimulator;

import com.casinosimulator.wallet.Wallet;
import com.casinosimulator.roulette.Bet;
import com.casinosimulator.roulette.BetEvaluator;
import com.casinosimulator.roulette.Parite;
import com.casinosimulator.roulette.ResultatPartie;
import com.casinosimulator.roulette.RouletteCouleur;
import com.casinosimulator.roulette.RouletteGame;
import com.casinosimulator.roulette.RouletteWheel;

import java.util.Scanner;

public class CasinoSimulator {

    private static final Scanner CLAVIER = new Scanner(System.in);

    private static final long SOLDE_INITIAL = 1000;

    public static void main(String[] args) {

        Wallet portefeuille = new Wallet(SOLDE_INITIAL);
        RouletteWheel roulette = new RouletteWheel();
        BetEvaluator evaluateur = new BetEvaluator();

        RouletteGame jeu = new RouletteGame(
                portefeuille,
                roulette,
                evaluateur
        );

        System.out.println("================================");
        System.out.println("       CASINO SIMULATOR");
        System.out.println("       Roulette europeenne");
        System.out.println("================================");

        boolean continuer = true;

        while (continuer && portefeuille.getSolde() > 0) {

            System.out.println("\nVotre solde : "
                    + portefeuille.getSolde() + " credits");

            Bet mise = creerMise(portefeuille.getSolde());

            System.out.println("\nVotre mise : "
                    + mise.getMontant() + " credits");

            System.out.println("\nLa roulette tourne...");
            System.out.println("Bonne chance !\n");

            ResultatPartie resultat = jeu.jouer(mise);

            afficherResultat(resultat, portefeuille);

            if (portefeuille.getSolde() <= 0) {
                System.out.println("\nVous n'avez plus de credits !");
                break;
            }

            continuer = demanderRejouer();
        }

        System.out.println("\n================================");
        System.out.println("       FIN DE LA PARTIE");
        System.out.println("Solde final : "
                + portefeuille.getSolde() + " credits");
        System.out.println("Merci d'avoir joue !");
        System.out.println("================================");

    }

    private static Bet creerMise(long solde) {

        System.out.println("\nChoisissez votre type de mise :");
        System.out.println("1. Numero");
        System.out.println("2. Couleur (Rouge / Noir)");
        System.out.println("3. Parite (Pair / Impair)");

        int choix = lireEntierEntre("Votre choix : ", 1, 3);

        long montant = lireMontant(solde);

        return switch (choix) {

            case 1 -> {
                int numero = lireEntierEntre(
                        "Sur quel numero voulez-vous miser ? ",
                        0,
                        36
                );

                yield new Bet(montant, numero);
            }

            case 2 -> {
                System.out.println("\n1. Rouge");
                System.out.println("2. Noir");

                int couleur = lireEntierEntre(
                        "Votre choix : ",
                        1,
                        2
                );

                RouletteCouleur choixCouleur =
                        couleur == 1
                                ? RouletteCouleur.ROUGE
                                : RouletteCouleur.NOIR;

                yield new Bet(montant, choixCouleur);
            }

            case 3 -> {
                System.out.println("\n1. Pair");
                System.out.println("2. Impair");

                int parite = lireEntierEntre(
                        "Votre choix : ",
                        1,
                        2
                );

                Parite choixParite =
                        parite == 1
                                ? Parite.PAIR
                                : Parite.IMPAIR;

                yield new Bet(montant, choixParite);
            }

            default -> throw new IllegalStateException(
                    "Choix invalide."
            );
        };
    }

    private static void afficherResultat(
            ResultatPartie resultat,
            Wallet portefeuille) {

        System.out.println("================================");
        System.out.println("          RESULTAT");
        System.out.println("================================");

        System.out.println("\n       " + resultat.getNumero()
                + " " + resultat.getCouleur());

        if (resultat.estMiseGagnante()) {

            long profitNet =
                    resultat.getGain() - resultat.getMontantMise();

            System.out.println("\nFELICITATIONS ! VOUS AVEZ GAGNE !");
            System.out.println("Mise : "
                    + resultat.getMontantMise() + " credits");
            System.out.println("Paiement total : "
                    + resultat.getGain() + " credits");
            System.out.println("Profit net : "
                    + profitNet + " credits");

        } else {

            System.out.println("\nDommage ! Vous avez perdu.");
            System.out.println("Mise perdue : "
                    + resultat.getMontantMise() + " credits");
        }

        System.out.println("\nNouveau solde : "
                + portefeuille.getSolde() + " credits");

        System.out.println("================================");
    }

    private static int lireEntierEntre(
            String message,
            int minimum,
            int maximum) {

        while (true) {

            System.out.print(message);

            try {

                int valeur = Integer.parseInt(CLAVIER.nextLine());

                if (valeur >= minimum && valeur <= maximum) {
                    return valeur;
                }

                System.out.println(
                        "Veuillez entrer une valeur entre "
                                + minimum + " et " + maximum + "."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Veuillez entrer un nombre entier valide."
                );
            }
        }
    }

    private static long lireMontant(long solde) {

        while (true) {

            System.out.print(
                    "Combien voulez-vous miser ? (1 a "
                            + solde + ") : "
            );

            try {

                long montant = Long.parseLong(CLAVIER.nextLine());

                if (montant > 0 && montant <= solde) {
                    return montant;
                }

                System.out.println(
                        "La mise doit etre positive et ne pas depasser "
                                + "votre solde."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Veuillez entrer un montant valide."
                );
            }
        }
    }

    private static boolean demanderRejouer() {

        while (true) {

            System.out.print("\nVoulez-vous rejouer ? (O/N) : ");

            String reponse = CLAVIER.nextLine()
                    .trim()
                    .toUpperCase();

            if (reponse.equals("O")) {
                return true;
            }

            if (reponse.equals("N")) {
                return false;
            }

            System.out.println("Veuillez repondre par O ou N.");
        }
    }
}
