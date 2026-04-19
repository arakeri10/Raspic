package fr.arakeri10.raspik;

import fr.arakeri10.raspik.software.cli.Menu;
import fr.arakeri10.raspik.software.cli.Software;
import fr.arakeri10.raspik.software.gui.SoftwareGUI;

import javafx.application.Application;

/**
 * Point d'entrée du programme.
 * Lance la version console de l'application Raspik.
 * (La version graphique JavaFX peut être activée si nécessaire.)
 */
public class Raspic {

    /**
     * Méthode principale.
     * Démarre le logiciel en mode console.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {

        System.out.println("Bienvenue dans Raspik - Logiciel de gestion de Raspberry Pi");
        System.out.println("Choisissez le programme.");
        System.out.println("1. Version console");
        System.out.println("2. Version graphique");
        System.out.println("3. Quitter");
        switch (Menu.getIntValue()) {
            case 1:
                new Software().run();   // Lance la version console
                break;
            case 2:
                Application.launch(SoftwareGUI.class, args);   // Version graphique
                break;
            case 3:
                System.out.println("Merci d'avoir utilisé Raspik. À bientôt !");
                System.exit(0);
                break;
            default:
                System.out.println("Option invalide. Veuillez choisir 1, 2 ou 3.");
                break;
        }

    }
}
