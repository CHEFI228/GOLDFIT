/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.goldfit;

/**
 *
 * @author luisa
 */
public class BASICA extends MEMBRESIA {
    
    @Override
    public double calcularMensualidad() {
        return Precio;
    }

    @Override
    public void mostrarBeneficios() {
        System.out.println("Beneficios: Acceso al area de pesas y maquinas.");
    }
}