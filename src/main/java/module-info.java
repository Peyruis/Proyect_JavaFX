module org.example.bankingapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    exports org.example.bankingapp.Apply;
    opens org.example.bankingapp.Controllers to javafx.fxml;
}