/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kennethvelasquez.view;

import javafx.scene.layout.Pane;
import javafx.scene.control.ComboBox;
import com.kennethvelasquez.model.Persona;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;

/**
 *
 * @author STEPHRYS
 */
public class RegistroView {

    private static RegistroView instanciaRegistroView;
    private Pane instanciaPanel;
    private Label lblTipoPersona;
    private ComboBox<Persona> cmbTipoPersona;
    private VBox cajaVertical;
    private GridPane formulario;

    //ATRIBUTOS DE PERSONA
    private Label lblNombres;
    private Label lblApellidos;
    private TextField txtNombres;
    private TextField txtApellidos;
    //ATRIBUTOS DE ESTUDIANTE
    private Label lblNumeroCarne;
    private Label lblGradoEstudiante;
    private Label lblAprobado;
    private TextField txtNumeroCarne;
    private TextField txtGradoEstudiante;
    private CheckBox cbAprobado;
    //ATRIBUTOS DE MAESTRO
    private Label lblActivo;
    private Label lblCurso;
    private Label lblGradoMaestro;
    private RadioButton rbActivo;
    private TextField txtCurso;
    private TextField txtGradoMaestro;

    //BOTONES
    private Button btnGuardar;
    private Button btnLimpiar;

    private RegistroView() {
        construirVista();
    }

    public void construirVista() {
        instanciaPanel = new Pane();

        cajaVertical = new VBox(10);

        lblTipoPersona = new Label("Seleccione el tipo de persona a registrar");
        cmbTipoPersona = new ComboBox<>();

        formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);

        // Persona
        lblNombres = new Label("Nombres:");
        lblApellidos = new Label("Apellidos:");
        txtNombres = new TextField();
        txtApellidos = new TextField();

        // Estudiante
        lblNumeroCarne = new Label("Número de Carné:");
        lblGradoEstudiante = new Label("Grado:");
        lblAprobado = new Label("Aprobado:");
        txtNumeroCarne = new TextField();
        txtGradoEstudiante = new TextField();
        cbAprobado = new CheckBox();

        // Maestro
        lblActivo = new Label("Activo:");
        lblCurso = new Label("Curso:");
        lblGradoMaestro = new Label("Grado:");
        rbActivo = new RadioButton();
        txtCurso = new TextField();
        txtGradoMaestro = new TextField();

        // Botones
        btnGuardar = new Button("Guardar");
        btnLimpiar = new Button("Limpiar");

        int fila = 0;

        // Persona
        formulario.add(lblNombres, 0, fila);
        formulario.add(txtNombres, 1, fila++);

        formulario.add(lblApellidos, 0, fila);
        formulario.add(txtApellidos, 1, fila++);

        // Estudiante
        formulario.add(lblNumeroCarne, 0, fila);
        formulario.add(txtNumeroCarne, 1, fila++);

        formulario.add(lblGradoEstudiante, 0, fila);
        formulario.add(txtGradoEstudiante, 1, fila++);

        formulario.add(lblAprobado, 0, fila);
        formulario.add(cbAprobado, 1, fila++);

        // Maestro
        formulario.add(lblActivo, 0, fila);
        formulario.add(rbActivo, 1, fila++);

        formulario.add(lblCurso, 0, fila);
        formulario.add(txtCurso, 1, fila++);

        formulario.add(lblGradoMaestro, 0, fila);
        formulario.add(txtGradoMaestro, 1, fila++);

        // Botones
        formulario.add(btnGuardar, 0, fila);
        formulario.add(btnLimpiar, 1, fila);

        cajaVertical.getChildren().addAll(lblTipoPersona, cmbTipoPersona, formulario);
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

    public static RegistroView getInstanciaRegistroView() {
        if (instanciaRegistroView == null) {
            instanciaRegistroView = new RegistroView();
        }
        return instanciaRegistroView;
    }

    public Pane getInstanciaPanel() {
        return instanciaPanel;
    }
}
