/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.goldfit;

/**
 *
 * @author luisa
 */
public class FAMILIAR extends MEMBRESIA{

    public int Integrantes;

    public void registrarFamilia(String nombre, double precio, int integrantes) {
        Cliente = nombre;
        Precio = precio;
        Integrantes = integrantes;
    }

    @Override
    public double calcularMensualidad() {
        return Precio + (Integrantes * 150);
    }

    @Override
    public void mostrarBeneficios() {
        System.out.println("Beneficios: Acceso familiar para " + Integrantes + " integrantes.");
    }

    public void mostrarClasesFamiliares() {
        System.out.println("Incluye clases grupales familiares.");
    }
}