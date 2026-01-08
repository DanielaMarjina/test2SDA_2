package com.example.test2sda_2;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class PanouGrafic extends Application {
    private Stage mainStage;
    private Button btnIncarcaDate = new Button("Incarca Date");
    private Button btnSalveazaDate = new Button("Salveaza Date");
    private Button btnAfiseazaDate = new Button("Afiseaza Date");
    private Button btnInfoAutor = new Button("Info Autor");

    private Text cautaDupatxt = new Text("Cauta dupa");
    private ChoiceBox<String> choiceBox = new ChoiceBox<>();
    private TextField textField = new TextField();
    private Button btnCauta = new Button("Cauta");
    private Button btnAdauga = new Button("Adauga");
    private Button btnSterge = new Button("Sterge");

    private ListView<String> listView = new ListView<>();
    private TextArea textArea = new TextArea();

    private LinkedList<Masina> masini = new LinkedList<>();

    private File deschideFisier(boolean citire) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Alegeti un fisier");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Text files", "*.txt"));
        File selectedFile = citire ? fileChooser.showOpenDialog(mainStage) :
                fileChooser.showSaveDialog(mainStage);
        return selectedFile;
    }

    private ListView<String> getListView() {
        ObservableList<String> data = FXCollections.observableArrayList("Disponibile", "Indisponibile");
        listView.setItems(data);
        listView.getSelectionModel().selectedItemProperty().addListener((observableValue, s, t1) -> {
            if (t1 != null) {
                if (masini.isEmpty()) {
                    textArea.appendText("Nu exista masini!");
                    return;
                }
                boolean gasit = false;
                textArea.clear();
                if (t1.equalsIgnoreCase("Disponibile")) {
                    for (Masina masina : masini) {
                        if (masina.getDisponibilitate().equalsIgnoreCase("Disponibil")) {
                            gasit = true;
                            textArea.appendText(masina.toString() + "\n");
                        }
                    }
                } else if (t1.equalsIgnoreCase("Indisponibile")) {
                    for (Masina masina : masini) {
                        if (masina.getDisponibilitate().equalsIgnoreCase("Indisponibil")) {
                            textArea.appendText(masina.toString() + "\n");
                            gasit = true;
                        }
                    }
                }
                if (!gasit)
                    textArea.appendText("\nNu sunt masine de acest gen!\n");

            }
        });
        return listView;
    }

    private ChoiceBox<String> getChoiceBox(){
        ObservableList<String> data=FXCollections.observableArrayList("Numar","Model");
        choiceBox.setItems(data);
        choiceBox.getSelectionModel().selectFirst();
        return choiceBox;
    }


    private VBox getPanou() {
        btnIncarcaDate.setOnAction(actionEvent -> {
            File fisier = deschideFisier(true);
            Scanner sc = null;
            try {
                sc = new Scanner(fisier);
                while (sc.hasNextLine()) {
                    String linie = sc.nextLine();
                    if (linie.isEmpty())
                        continue;
                    String parts[] = linie.split(",");
                    String model = parts[0];
                    String nrInmatriculare = parts[1];
                    String disponibilitate = parts[2];
                    Masina masina = new Masina(model, nrInmatriculare, disponibilitate);
                    masini.add(masina);
                }
                sc.close();
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        });
        btnAfiseazaDate.setOnAction(actionEvent -> {
            if (!masini.isEmpty()) {
                textArea.appendText("\nMODEL        NUMAR\n" +
                        "-----------------\n");
                for (Masina masina : masini) {
                    textArea.appendText(masina.toString() + "\n");
                }
            } else
                textArea.appendText("Nu sunt date de afisat");
        });
        btnSalveazaDate.setOnAction(actionEvent -> {
            File fisier = deschideFisier(false);
            if (fisier == null)
                return;
            else {
                try {
                    FileWriter fw = new FileWriter(fisier);
                    String sir = textArea.getText();
                    String subsiruri[] = sir.split("\n");
                    for (String subsir : subsiruri)
                        fw.write(subsir + "\n");
                    fw.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        });
        btnInfoAutor.setOnAction(actionEvent -> {
            textArea.appendText("\nMarjina Daniela\n");
        });
        btnSterge.setOnAction(actionEvent -> {
            String sir = textField.getText();
            if (sir.isEmpty()) {
                textArea.appendText("Introduceti masina!");
                return;
            }
            if (masini.isEmpty()) {
                textArea.appendText("Nu exista masini!");
                return;
            }
            Iterator<Masina> it = masini.iterator();
            String subsir[] = sir.split(",");
            boolean gasit=false;
            while (it.hasNext()) {
                Masina m=it.next();
                if (m.getModel().equalsIgnoreCase(subsir[0])
                        && m.getNrInmatriculare().equalsIgnoreCase(subsir[1])) {
                    it.remove();
                    gasit=true;
                }
            }
            if(!gasit)
                textArea.appendText("\nNu exista asa masina!\n");

        });
        btnAdauga.setOnAction(actionEvent -> {
            String sir = textField.getText();
            if (sir.isEmpty()) {
                textArea.appendText("Introduceti masina!");
                return;
            }
            String subsir[] = sir.split(",");
            String model = subsir[0];
            String nrInmatriculare = subsir[1];
            Masina masina = new Masina(model, nrInmatriculare, "disponibil");
            masini.add(masina);

        });
        btnCauta.setOnAction(actionEvent -> {
            choiceBox=getChoiceBox();
        });
        btnCauta.setOnAction(actionEvent -> {
            String criteriu = choiceBox.getValue();
            String cautare = textField.getText().trim();

            if (criteriu == null || cautare.isEmpty()) {
                textArea.appendText("Selectati criteriul si introduceti text!\n");
                return;
            }

            if (masini.isEmpty()) {
                textArea.appendText("Nu exista masini!\n");
                return;
            }

            boolean gasit = false;
            textArea.clear();

            for (Masina m : masini) {
                if (criteriu.equals("Numar") &&
                        m.getNrInmatriculare().equalsIgnoreCase(cautare)) {
                    textArea.appendText(m.toString() + "\n");
                    gasit = true;
                }

                if (criteriu.equals("Model") &&
                        m.getModel().equalsIgnoreCase(cautare)) {
                    textArea.appendText(m.toString() + "\n");
                    gasit = true;
                }
            }

            if (!gasit)
                textArea.appendText("Masina nu a fost gasita!\n");
        });


        choiceBox=getChoiceBox();
        listView = getListView();
        HBox rand1 = new HBox(10, btnIncarcaDate, btnSalveazaDate, btnAfiseazaDate, btnInfoAutor);
        HBox rand2 = new HBox(10, cautaDupatxt, choiceBox, textField, btnCauta, btnAdauga, btnSterge);
        HBox rand3 = new HBox(10, listView, textArea);
        VBox panou = new VBox(10, rand1, rand2, rand3);
        panou.setPadding(new Insets(10));
        return panou;
    }

    @Override
    public void start(Stage stage) throws Exception {
        mainStage = stage;
        Scene scene = new Scene(getPanou(), 600, 600);
        stage.setTitle("Gestiune parc auto");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
