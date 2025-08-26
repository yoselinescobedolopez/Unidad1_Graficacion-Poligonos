module com.yoselinsystems.poligonos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.yoselinsystems.poligonos to javafx.fxml;
    exports com.yoselinsystems.poligonos;
    exports com.yoselinsystems.poligonos.controller;
    opens com.yoselinsystems.poligonos.controller to javafx.fxml;
}

