package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.scene.web.WebView;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDate;
import javafx.stage.FileChooser;
import java.io.File;

import javafx.scene.image.Image;

public class MainController {

    @FXML private WebView logoWebView;
    @FXML private TextField tfRequestNumber;
    @FXML private TextField tfRequestDate;
    @FXML private TextField tfClientFullName;
    @FXML private TextField tfClientPhone;
    @FXML private TextField tfClientEmail;
    @FXML private TextField tfPassportSeriesNumber;
    @FXML private TextField tfPassportIssuedBy;
    @FXML private TextArea taClientWishes;

    @FXML private TextField tfCountry;
    @FXML private TextField tfResort;
    @FXML private TextField tfHotelName;
    @FXML private TextField tfHotelStars;
    @FXML private TextField tfMealType;
    @FXML private TextField tfRoomType;
    @FXML private TextField tfStartDate;
    @FXML private TextField tfEndDate;
    @FXML private TextField tfAdults;
    @FXML private TextField tfChildren;
    @FXML private CheckBox chkTransfer;
    @FXML private CheckBox chkInsurance;
    @FXML private TextField tfTourOperator;

    @FXML private TextField tfContractNumber;
    @FXML private DatePicker dpContractDate;
    @FXML private TextField tfTotalPrice;
    @FXML private TextField tfPrepayment;
    @FXML private TextField tfRemainingAmount;
    @FXML private DatePicker dpFinalPaymentDate;

    @FXML private Button btnClearAll;
    @FXML private Button btnLoadFromRequest;
    @FXML private Button btnGenerateDoc;

    @FXML private Label lblStatus;


    @FXML
    public void initialize() {
        logoWebView.setPageFill(Color.TRANSPARENT);

        String svgUrl = getClass().getResource("letters.svg").toExternalForm();
        String html = "<html><body style='margin:0;padding:0;overflow:hidden;'>" +
                "<img src='" + svgUrl + "' width='100%' height='100%'/>" +
                "</body></html>";
        logoWebView.getEngine().loadContent(html);
    }

    @FXML
    private void handleLoadRequest() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("request_select.fxml"));
            Parent root = loader.load();

            Stage modalStage = new Stage();
            modalStage.setTitle("База заявок клиентов");
            modalStage.getIcons().add(new Image(getClass().getResourceAsStream("logo.png")));
            modalStage.initModality(Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnLoadFromRequest.getScene().getWindow());
            modalStage.setScene(new Scene(root));
            modalStage.showAndWait();

            RequestSelectController controller = loader.getController();
            Request chosen = controller.getSelectedRequest();

            if (chosen != null) {
                fillFormWithRequest(chosen);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void fillFormWithRequest(Request req) {
        tfRequestNumber.setText(String.valueOf(req.getId()));
        tfRequestDate.setText(req.getAccessDate());
        tfClientFullName.setText(req.getFullName());
        tfClientPhone.setText(req.getPhoneNumber());
        tfClientEmail.setText(req.getEmail());

        tfPassportSeriesNumber.setText(req.getPassportNumber() != null ? req.getPassportNumber() : "");
        tfPassportIssuedBy.setText(req.getIssuedBy() != null ? req.getIssuedBy() : "");
        taClientWishes.setText(req.getWishes());

        Tour tour = req.getTour();
        if (tour != null) {
            tfCountry.setText(tour.getCountry());
            tfResort.setText(tour.getResort());
            tfHotelName.setText(tour.getHotel());
            tfHotelStars.setText(tour.getHotelStars() + "*");
            tfMealType.setText(tour.getCatering());
            tfRoomType.setText(tour.getRoom());
            tfStartDate.setText(tour.getArrival());
            tfEndDate.setText(tour.getDeparture());
            tfAdults.setText(String.valueOf(tour.getAdults()));
            tfChildren.setText(String.valueOf(tour.getChilren()));

            chkTransfer.setSelected(tour.isAHAEnabled());
            chkInsurance.setSelected(tour.isHealthInsuranceEnabled());
            tfTourOperator.setText(tour.getTourOperator());

            tfTotalPrice.setText(String.valueOf(tour.getPrice()));
            String contractNum = String.format("%03d-%ty", req.getId(), LocalDate.now());
            tfContractNumber.setText(contractNum);
        }
    }

    @FXML
    private void handleClearAll() {
        tfRequestNumber.clear();
        tfRequestDate.clear();
        tfClientFullName.clear();
        tfClientPhone.clear();
        tfClientEmail.clear();
        tfPassportSeriesNumber.clear();
        tfPassportIssuedBy.clear();
        taClientWishes.clear();

        tfCountry.clear();
        tfResort.clear();
        tfHotelName.clear();
        tfHotelStars.clear();
        tfMealType.clear();
        tfRoomType.clear();
        tfStartDate.clear();
        tfEndDate.clear();
        tfAdults.clear();
        tfChildren.clear();
        tfTourOperator.clear();

        chkTransfer.setSelected(false);
        chkInsurance.setSelected(false);

        tfContractNumber.clear();
        dpContractDate.setValue(null);
        tfTotalPrice.clear();
        tfPrepayment.clear();
        tfRemainingAmount.clear();
        dpFinalPaymentDate.setValue(null);
    }

    @FXML
    private void handleGenerateDocument() {
        if (tfClientFullName.getText().isEmpty() || tfContractNumber.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Выберите заявку и укажите номер договора!");
            alert.showAndWait();
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Сохранить договор");
        fileChooser.setInitialFileName("Договор_" + tfContractNumber.getText() + ".pdf");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF файлы (*.pdf)", "*.pdf"));

        File file = fileChooser.showSaveDialog(tfContractNumber.getScene().getWindow());

        if (file != null) {
            try {
                PDFGenerator.generate(
                        file,
                        tfContractNumber.getText(),
                        dpContractDate.getValue() != null ? dpContractDate.getValue().toString() : "",
                        tfClientFullName.getText(),
                        tfClientPhone.getText(),
                        tfClientEmail.getText(),
                        tfPassportSeriesNumber.getText(),
                        tfPassportIssuedBy.getText(),
                        tfCountry.getText(),
                        tfResort.getText(),
                        tfHotelName.getText(),
                        tfHotelStars.getText(),
                        tfMealType.getText(),
                        tfRoomType.getText(),
                        tfStartDate.getText(),
                        tfEndDate.getText(),
                        tfAdults.getText(),
                        tfChildren.getText(),
                        chkTransfer.isSelected(),
                        chkInsurance.isSelected(),
                        tfTourOperator.getText(),
                        tfTotalPrice.getText(),
                        tfPrepayment.getText(),
                        tfRemainingAmount.getText(),
                        dpFinalPaymentDate.getValue() != null ? dpFinalPaymentDate.getValue().toString() : ""
                );

                Alert success = new Alert(Alert.AlertType.INFORMATION, "Договор успешно сохранён:\n" + file.getAbsolutePath());
                success.showAndWait();

                if (java.awt.Desktop.isDesktopSupported()) {
                    java.awt.Desktop.getDesktop().open(file);
                }

            } catch (Exception e) {
                e.printStackTrace();
                Alert error = new Alert(Alert.AlertType.ERROR, "Ошибка при создании PDF: " + e.getMessage());
                error.showAndWait();
            }
        }
    }
}
