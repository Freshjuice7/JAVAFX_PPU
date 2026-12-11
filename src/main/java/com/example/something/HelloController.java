package com.example.something;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Scanner;


public class HelloController {
    static Scanner sc = new Scanner(System.in);

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";

    int savedBooks = 0;

    Path path = Path.of("Data", "knihy.txt");

    @FXML
    private TextField nazevKnihy;
    @FXML
    private TextField autor;
    @FXML
    private TextField rokVydani;
    @FXML
    private TextField poznamka;
    @FXML
    private Label pocetUlozenich;
    @FXML
    private Label ulozeniLabel;



    @FXML
    protected void saveButton() {

        try {
            if (rokVydani.getText().isEmpty() || poznamka.getText().isEmpty() || nazevKnihy.getText().isEmpty() || autor.getText().isEmpty() || Integer.parseInt(rokVydani.getText()) > 0 || Integer.parseInt(rokVydani.getText()) < 2027) {
                return;
            }
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }



        try {
            if (!Files.exists(path.getParent())) {
                Files.createDirectories(path.getParent());
            }
            try (BufferedWriter writer = Files.newBufferedWriter(path,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {

                writer.write("Název: " + nazevKnihy.getText() + "\n" +
                        "Autor: " + autor.getText() + "\n" +
                        "Rok vydání: " + rokVydani.getText() + "\n" +
                        "Poznámka: " + poznamka.getText() + "\n" +
                        "----------------------------");
                writer.newLine();

                savedBooks++;
                pocetUlozenich.setText(Integer.toString(savedBooks));
                ulozeniLabel.setText("Kniha byla uložena");
                cancelButton();
            }
        } catch (IOException e) {
            System.out.println("Chyba při zápisu do souboru:");
            e.printStackTrace();
        }
    }


    @FXML
    protected void cancelButton() {
        nazevKnihy.clear();
        autor.clear();
        rokVydani.clear();
        poznamka.clear();
        ulozeniLabel.setText("");
    }

    @FXML
    protected void handleShowAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Ukončení aplikace");
        alert.setHeaderText("Ukončení aplikace");
        alert.setContentText("Pozor, chystáte se zavřit aplikaci Úkolníček. Pokud bylo zavření omyl stistkněte x v pravo nahoře!");
        alert.showAndWait();
    }

    @FXML
    protected void closeButton() {
        System.exit(0);
    }
}
