/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.goldfit;

/**
 *
 * @author luisa
 */
public class GOLDFIT {
 public static void main(String[] args) {

        BASICA mB = new BASICA();
        PREMIUM mP = new PREMIUM();
        ESTUDIANTE mE = new ESTUDIANTE();
        FAMILIAR mF = new FAMILIAR();

        mB.registrarDatos("Gabo", 500);
        mP.registrarDatos("Bodo", 500);
        mE.registrarDatos("Luz", 500);
        mF.registrarFamilia("Familia Basilio", 500, 4);

        mP.mostrarDatos();
        mP.mostrarBeneficios();
        System.out.println("Mensualidad: $" + mP.calcularMensualidad());

        System.out.println("-------------------------");

        mB.mostrarDatos();
        mB.mostrarBeneficios();
        System.out.println("Mensualidad: $" + mB.calcularMensualidad());

        System.out.println("-------------------------");

        mE.mostrarDatos();
        mE.mostrarBeneficios();
        System.out.println("Mensualidad: $" + mE.calcularMensualidad());

        System.out.println("-------------------------");

        mF.mostrarDatos();
        mF.mostrarBeneficios();
        System.out.println("Mensualidad: $" + mF.calcularMensualidad());
    }
}