/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.goldfit;

/**
 *
 * @author luisa
 */
public class PREMIUM extends MEMBRESIA {
    
    @Override
    public double calcularMensualidad() {
        return Precio + 200;
    }

    @Override
    public void mostrarBeneficios() {
        System.out.println("Beneficios: Acceso completo, entrenador personal y clases grupales.");
    }

    public void asignarEntrenador() {
        System.out.println("Se asigno un entrenador personal al cliente.");
    }
}