/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.JOptionPane;
import modelo.CuentaAhorros;

/**
 *
 * @author efrai
 */
public class ControladorCuenta {

    private CuentaAhorros cuenta;

    public void crearCuenta() {
        String titular = JOptionPane.showInputDialog("Ingrese el nombre completo del titular:");
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");
        double saldoInicial = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el saldo inicial:"));
        cuenta = new CuentaAhorros(numero, titular, saldoInicial);
    }

    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null, cuenta.toString(), "Datos de la cuenta", JOptionPane.INFORMATION_MESSAGE);
    }

    public void reembolsar() {
        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a reembolsar:"));
        cuenta.reembolsar(monto, "Ajuste por inconsistencia");
        JOptionPane.showMessageDialog(null, "Reembolso exitoso.\nNuevo saldo: $" + cuenta.getSaldo());
    }

    public void consignar() {
        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a consignar:"));
        if (cuenta.consignar(monto)) {
            JOptionPane.showMessageDialog(null, "Consignación exitosa.\nNuevo saldo: $" + cuenta.getSaldo());
        } else {
            JOptionPane.showMessageDialog(null, "Consignación fallida (monto inválido).");
        }
    }

    public void retirar() {
        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a retirar:"));
        if (cuenta.retirar(monto)) {
            JOptionPane.showMessageDialog(null, "Retiro exitoso.\nNuevo saldo: $" + cuenta.getSaldo());
        } else {
            JOptionPane.showMessageDialog(null, "Retiro fallido. Fondos insuficientes o monto inválido.");
        }
    }
}
