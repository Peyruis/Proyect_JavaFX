package org.example.bankingapp.Controllers;

import Pathz.PATH;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.bankingapp.Apply.App;
import org.example.bankingapp.Model.BankService;
import org.example.bankingapp.Scenes.SceneManager;

public class RegistrarController {






    @FXML
    private TextField txtSaldoInicial;

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtPassword;

    @FXML
    void btnRegistrar(ActionEvent event) {
      Register();
    }

    @FXML
    void btnVolver(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_LOGIN_RESOURCE,"Login");
    }





    private void Register() {

        String user = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();
        String saldo_text = txtSaldoInicial.getText().trim();

        if (user.isEmpty() || password.isEmpty() || saldo_text.isEmpty()) {
            App.showMessage("Error","Todos los campos son obligatorios", Alert.AlertType.ERROR);
            return;
        }

        if (user.length() < 2) {
            App.showMessage("Error", "El usuario debe tener al menos 4 caracteres", Alert.AlertType.ERROR);
            return;
        }

        if (password.length() < 2) {
            App.showMessage("Error", "La contraseña debe tener al menos 6 caracteres", Alert.AlertType.ERROR);
            return;
        }




        double saldo;
        try {
            saldo = Double.parseDouble(saldo_text);
        } catch (NumberFormatException e) {
            App.showMessage("Error Excepcion", "El saldo debe ser un número válido", Alert.AlertType.ERROR);
            return;
        }

        if (saldo < 0) {
            App.showMessage("Error", "El saldo no puede ser negativo", Alert.AlertType.ERROR);
            return;
        }


        boolean registro = BankService.registrarUsuario(user,password,saldo);


        if (registro)
            App.showMessage("Register", "Register Success", Alert.AlertType.INFORMATION);
        else {
            App.showMessage("Register","Error al registrar", Alert.AlertType.ERROR);
        }
    }










    @FXML
    void initialize() {

    }


}
