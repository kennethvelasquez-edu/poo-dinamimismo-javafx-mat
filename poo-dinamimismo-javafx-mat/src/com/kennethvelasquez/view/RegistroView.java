/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kennethvelasquez.view;

import javafx.scene.layout.Pane;
import javafx.scene.control.ComboBox;
import com.kennethvelasquez.model.Persona;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
/**
 *
 * @author STEPHRYS
 */
public class RegistroView {
    private static RegistroView instanciaRegistroView;
    private Pane instanciaPanel;
    private Label lblTipoPersona;
    private ComboBox <Persona> cmbTipoPersona;
    private VBox cajaVertical;
    private GridPane formulario;
    
    private RegistroView(){
        construirVista();
    }
    public void construirVista(){
        instanciaPanel = new Pane();
        
        cajaVertical = new VBox(10);
        
        lblTipoPersona = new Label("Seleccione el tipo de persona a registrar");
        cmbTipoPersona = new ComboBox<>();
        
        formulario = new GridPane(15, 10);
        
        cajaVertical.getChildren().addAll(lblTipoPersona, cmbTipoPersona );
        instanciaPanel.getChildren().add(cajaVertical);
        
    }

    public ComboBox<Persona> getCmbTipoPersona() {
        return cmbTipoPersona;
    }

    public void setCmbTipoPersona(ComboBox<Persona> cmbTipoPersona) {
        this.cmbTipoPersona = cmbTipoPersona;
    }

    public VBox getCajaVertical() {
        return cajaVertical;
    }

    public void setCajaVertical(VBox cajaVertical) {
        this.cajaVertical = cajaVertical;
    }
    
    
    public static RegistroView getInstanciaRegistroView(){
        if( instanciaRegistroView == null )
            instanciaRegistroView = new RegistroView();
        return instanciaRegistroView;
    }
    
    public Pane getInstanciaPanel(){
        return instanciaPanel;
    }
}
