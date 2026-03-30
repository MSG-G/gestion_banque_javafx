package com.banking.digitalbankingproject.tools;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Outils {

    public static boolean isEmailValid(String email) {
        return false;
    }

    private void loadPage(ActionEvent event, String title, String url) throws IOException{
        URL resource = getClass().getResource(url);
        if (resource == null) {
            throw new IOException("FXML introuvable: " + url);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(resource);
        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle(title);
        stage.show();

        ((Node) event.getSource()).getScene().getWindow().hide();
    }

    public static void load(ActionEvent event, String title, String url) throws IOException{
        new Outils().loadPage(event, title, url);
    }
}
