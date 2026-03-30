package com.banking.digitalbankingproject.controller;

import com.banking.digitalbankingproject.database.Db;
import com.banking.digitalbankingproject.entity.Operation;
import com.banking.digitalbankingproject.service.impl.OperationImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class HistoriqueController implements Initializable {
    private final OperationImpl operationService = new OperationImpl();
    private int compteId;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy - HH:mm:ss");

    @FXML private TableView<Operation> transactionTable;
    @FXML private TableColumn<Operation, String> typeColumn;
    @FXML private TableColumn<Operation, Double> montantColumn;
    @FXML private TableColumn<Operation, String> dateColumn;
    @FXML private Button fermerButton;
    @FXML private Button genererReleveButton;

    private final Db db = new Db();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
            montantColumn.setCellValueFactory(new PropertyValueFactory<>("montant"));
            dateColumn.setCellValueFactory(new PropertyValueFactory<>("Date"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCompteId(int id) {
        this.compteId = id;
        loadHistorique();
    }

    private void loadHistorique() {
        if (compteId <= 0) {
            showNotification("Erreur", "Aucun compte sélectionné !", "ERROR");
            transactionTable.setItems(FXCollections.observableArrayList());
            return;
        }

        try {
            ObservableList<Operation> transactionList = operationService.getHistorique(compteId);
            transactionTable.setItems(FXCollections.observableArrayList(transactionList));
        } catch (Exception e) {
            showNotification("Erreur", "Impossible de charger l'historique", "ERROR");
        }
    }

    @FXML
    public void fermerFenetre() {
        Stage stage = (Stage) transactionTable.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void genererReleve() {
        if (compteId <= 0) {
            showNotification("Erreur", "Aucun compte sélectionné pour générer le relevé !", "ERROR");
            return;
        }

        ObservableList<Operation> transactionList = transactionTable.getItems();
        if (transactionList.isEmpty()) {
            showNotification("Avertissement", "Aucune opération à inclure dans le relevé !", "WARNING");
            return;
        }

        try {
            String numeroCompte = getNumeroCompteById(compteId);
            showNotification("Succès", "Relevé pour le compte " + numeroCompte + " généré !", "SUCCESS");
        } catch (SQLException e) {
            showNotification("Erreur", "Erreur lors de la génération du relevé : " + e.getMessage(), "ERROR");
        }
    }

    private void showNotification(String title, String message, String type) {
        Alert alert = new Alert(type.equals("SUCCESS") ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private String getNumeroCompteById(int compteId) throws SQLException {
        String sql = "SELECT numero FROM comptes WHERE id = ?";
        db.initPrepar(sql);
        db.getPstm().setInt(1, compteId);
        try (ResultSet rs = db.executeSelect()) {
            if (rs.next()) {
                return rs.getString("numero");
            } else {
                throw new SQLException("Compte non trouvé pour l'ID : " + compteId);
            }
        }
    }
}
