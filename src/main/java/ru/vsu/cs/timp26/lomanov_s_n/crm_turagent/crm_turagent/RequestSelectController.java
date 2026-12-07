package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class RequestSelectController {
    @FXML private TableView<Request> tableRequests;
    @FXML private TableColumn<Request, Integer> colId;
    @FXML private TableColumn<Request, String> colDate;
    @FXML private TableColumn<Request, String> colClient;
    @FXML private TableColumn<Request, String> colTour;
    @FXML private TableColumn<Request, Integer> colPrice;

    private Request selectedRequest;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getId()).asObject());
        colDate.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getAccessDate()));
        colClient.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFullName()));
        colTour.setCellValueFactory(cell -> {
            Tour t = cell.getValue().getTour();
            String info = (t != null) ? t.getCountry() + ", " + t.getHotel() : "Не указан";
            return new SimpleStringProperty(info);
        });
        colPrice.setCellValueFactory(cell -> {
            Tour t = cell.getValue().getTour();
            return new SimpleIntegerProperty(t != null ? t.getPrice() : 0).asObject();
        });
        tableRequests.setItems(FXCollections.observableArrayList(DB.getAllRequests()));

        tableRequests.setRowFactory(tv -> {
            TableRow<Request> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    selectedRequest = row.getItem();
                    closeWindow();
                }
            });
            return row;
        });
    }

    @FXML
    private void handleSelect() {
        Request chosen = tableRequests.getSelectionModel().getSelectedItem();
        if (chosen == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Выберите заявку из списка!");
            alert.showAndWait();
            return;
        }
        selectedRequest = chosen;
        closeWindow();
    }

    @FXML
    private void handleCancel() {
        selectedRequest = null;
        closeWindow();
    }

    public Request getSelectedRequest() {
        return selectedRequest;
    }

    private void closeWindow() {
        Stage stage = (Stage) tableRequests.getScene().getWindow();
        stage.close();
    }
}
