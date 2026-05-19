/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.goldfit;

/**
 *
 * @author luisa
 */
public class ESTUDIANTE extends MEMBRESIA {
    
    @Override
    public double calcularMensualidad() {
        return Precio - 100;
    }

    @Override
    public void mostrarBeneficios() {
        System.out.println("Beneficios: Acceso al gimnasio con descuento de estudiante.");
    }

    public void aplicarDescuento() {
        System.out.println("Se aplico un descuento de $100 por ser estudiante.");
    }
}