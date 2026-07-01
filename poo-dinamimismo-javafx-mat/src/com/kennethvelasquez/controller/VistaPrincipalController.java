/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kennethvelasquez.controller;

import com.kennethvelasquez.view.VistaPrincipalView;
import com.kennethvelasquez.view.RegistroView;

public class VistaPrincipalController {
    private final VistaPrincipalView vistaPrincipalView;
    
    public VistaPrincipalController(VistaPrincipalView vistaPrincipal){
        this.vistaPrincipalView = vistaPrincipal;
        construirControladores();
        construirAcciones();
    }
    
    public void construirControladores(){
        new RegistroController( RegistroView.getInstanciaRegistroView() );
    }
    
    public void construirAcciones(){
        this.vistaPrincipalView.getTabRegistro().setContent(
            RegistroView
                    .getInstanciaRegistroView()
                    .getInstanciaPanel()
        );
    }
    
}
