package fr.arakeri10.raspik;

import fr.arakeri10.raspik.software.Software;
import fr.arakeri10.raspik.software.SoftwareGUI;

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

        new Software().run();   // Lance la version console

        // Application.launch(SoftwareGUI.class, args);   // Version graphique (désactivée)
    }
}
