package org.example.bankingapp.Controllers;

import Pathz.PATH;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import org.example.bankingapp.Apply.App;
import org.example.bankingapp.Model.Account;
import org.example.bankingapp.Model.BankService;
import org.example.bankingapp.Scenes.SceneManager;

import static javafx.scene.control.Alert.AlertType.INFORMATION;
import static javafx.scene.control.Alert.AlertType.WARNING;


public class LoginController {


    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;


    @FXML
    public void btnLogin(ActionEvent event) {
        login();

    }
    @FXML
    void btnRegistrarse(ActionEvent event) {
        onRegister();
    }





// Validacion




    private void login() {
        String username = txtUsername.getText().trim();
        char[] password = txtPassword.getText().toCharArray();

        boolean logeado = BankService.Auth(username, password);

        if(logeado) {
            App.showMessage("Login", "Success " + username, INFORMATION);
            onLogin();
        }
        else
            App.showMessage("Error","Error al ingresar", WARNING);

    }




















// Change Scenes
    private void onLogin() {
        SceneManager.switchScenes(PATH.FXML_RESOURCE,"BankingApp");
    }

    private void onRegister() {
        SceneManager.switchScenes(PATH.FXML_REGISTER_RESOURCE,"Registrar Cuenta");
    }


    @FXML
    void initialize() {

    }

}
