package org.example.bankingapp.Controllers;

import Pathz.PATH;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import org.example.bankingapp.Model.Account;
import org.example.bankingapp.Model.BankService;
import org.example.bankingapp.Scenes.SceneManager;



public class BankController {



    private Account acc;
    @FXML
    public void switchToScene(ActionEvent event) {
        onLogin();
    }

    @FXML
    private RadioButton radiobtnShowSaldo;

    @FXML
    private Label lblCuentaActual;

    @FXML
    private Label lbl_saldo;

    @FXML
    private TextField txtAmount;


    @FXML
    void btnDeposit(ActionEvent event) {
        Deposit();
        clean();
    }



    @FXML
    void btnRetirar(ActionEvent event) {

    }

    @FXML
    void btnTransfer(ActionEvent event) {

    }





    @FXML
    void rbtnShowSaldo(ActionEvent event) {
        showSaldo();
    }







    // Funcs
    private void Deposit() {
        double amount = Double.parseDouble(txtAmount.getText().trim());

        acc.deposit(amount);

        lbl_saldo.setText("Saldo : " + acc.getBalance());
    }

    private void showSaldo() {
        lbl_saldo.setVisible(true);
        lbl_saldo.setText("Saldo : " + acc.getBalance());
    }


    private void clean() {
        lbl_saldo.setVisible(false);
        txtAmount.setText("");
        radiobtnShowSaldo.setSelected(false);
    }


    private void onLogin() {
        SceneManager.switchScenes(PATH.FXML_LOGIN_RESOURCE, "LOGIN");
    }

    @FXML
    void initialize() {
        acc = BankService.getCurrentAcc();

        lbl_saldo.setVisible(false);
        lblCuentaActual.setText("Cuenta : " + acc.getUsername());
    }


}
