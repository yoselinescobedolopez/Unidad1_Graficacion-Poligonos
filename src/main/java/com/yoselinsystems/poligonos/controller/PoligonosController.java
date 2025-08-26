package com.yoselinsystems.poligonos.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class PoligonosController {
    @FXML
    private Button btnDibujar;

    @FXML
    protected void onDraw(ActionEvent event) {

        Polygon polygon = new Polygon();
        polygon.getPoints().addAll(new Double[]{
                300.0, 50.0,
                500.0, 250.0,
                100.0, 250.0
        });
        // Establecer colores
        polygon.setFill(Color.RED);
        Group root = new Group(polygon);
        btnDibujar.getScene().setRoot(root);
    }

    }


