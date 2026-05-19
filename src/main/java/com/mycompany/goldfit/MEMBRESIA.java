/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.goldfit;

/**
 *
 * @author luisa
 */
public class MEMBRESIA {
    
    public String Cliente;
    public double Precio;

    public void registrarDatos(String nombre, double precio) {
        Cliente = nombre;
        Precio = precio;
    }

    public double calcularMensualidad() {
        return Precio;
    }

    public void mostrarBeneficios() {
        System.out.println("Beneficios generales de la membresia.");
    }

    public void mostrarDatos() {
        System.out.println("Cliente: " + Cliente);
        System.out.println("Precio base: $" + Precio);
    }
}