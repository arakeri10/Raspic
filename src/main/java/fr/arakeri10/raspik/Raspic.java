package fr.arakeri10.raspik;

import fr.arakeri10.raspik.software.Software;
import fr.arakeri10.raspik.software.SoftwareGUI;

import javafx.application.Application;

public class Raspic {

    public static void main(String[] args) {

        new Software().run();

        // Application.launch(SoftwareGUI.class, args);

    }
}