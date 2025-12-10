module com.pcv {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.bootstrapfx.core;
    requires static lombok;

    opens com.pcv.ui to javafx.fxml;

    exports com.pcv;
}