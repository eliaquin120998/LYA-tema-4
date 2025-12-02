module com.eliaquinsystems.applicationfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.eliaquinsystems.applicationfx to javafx.fxml;
    exports com.eliaquinsystems.applicationfx;
}
