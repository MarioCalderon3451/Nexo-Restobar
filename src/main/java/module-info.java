module nexobar.com.example.nexorestobar {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens nexobar.com.example.nexorestobar to javafx.fxml;
    exports nexobar.com.example.nexorestobar;
}