package com.example.umcalc;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    public TextField primeiroNumero;
    @FXML
    public TextField segundoNumero;
    @FXML
    private Label resultado;

    @FXML
    protected void adicao() {

        String texto1 = this.primeiroNumero.getText();
        String texto2 = this.segundoNumero.getText();
        int numero1 = Integer.parseInt(texto1);
        int numero2 = Integer.parseInt(texto2);
        int operacao = numero1 + numero2;
        this.resultado.setText("Resultado: " + operacao);


    }

    @FXML
    protected void subtracao() {

        String texto1 = this.primeiroNumero.getText();
        String texto2 = this.segundoNumero.getText();
        int numero1 = Integer.parseInt(texto1);
        int numero2 = Integer.parseInt(texto2);
        int operacao = numero1 - numero2;
        this.resultado.setText("Resultado: " + operacao);


    }

    @FXML
    protected void multiplicacao() {

        String texto1 = this.primeiroNumero.getText();
        String texto2 = this.segundoNumero.getText();
        int numero1 = Integer.parseInt(texto1);
        int numero2 = Integer.parseInt(texto2);
        int operacao = numero1 * numero2;
        this.resultado.setText("Resultado: " + operacao);


    }

    @FXML
    protected void divisao() {

        String texto1 = this.primeiroNumero.getText();
        String texto2 = this.segundoNumero.getText();
        int numero1 = Integer.parseInt(texto1);
        int numero2 = Integer.parseInt(texto2);
        int operacao = numero1 / numero2;
        this.resultado.setText("Resultado: " + operacao);


    }

}