package com.banking.digitalbankingproject.tools;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class Notification {

    public static void NotifSuccess(String titre, String message){
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void NotifError(String titre, String message){
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
