/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ControladorCuenta;
import javax.swing.JOptionPane;

/**
 *
 * @author efrai
 */
public class InterfazCuenta {

    public void iniciar() {
        ControladorCuenta controlador = new ControladorCuenta();
        controlador.crearCuenta();

        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog("""
                    --- MENÚ CUENTA DE AHORROS ---
                    1. Mostrar datos de la cuenta
                    2. Realizar reembolso
                    3. Consignar dinero
                    4. Retirar dinero
                    0. Salir
                    Seleccione una opción:
                    """));

            switch (opcion) {
                case 1 ->
                    controlador.mostrarDatos();
                case 2 ->
                    controlador.reembolsar();
                case 3 ->
                    controlador.consignar();
                case 4 ->
                    controlador.retirar();
                case 0 ->
                    JOptionPane.showMessageDialog(null, "Gracias por usar el sistema.");
                default ->
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (opcion != 0);
    }
}


