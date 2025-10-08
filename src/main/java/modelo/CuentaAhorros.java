/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author efrai
 */
public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(String numeroCuenta, String titular, double saldo) {
        super(numeroCuenta, titular, saldo);
    }

    @Override
    public boolean consignar(double monto) {
        if (monto < 10000) {
            return false; 
        }
        saldo += monto;
        return true;
    }

    public void reembolsar(double monto, String motivo) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Reembolso realizado por: " + motivo);
        }
    }

    public void reembolsar(double monto) {
        reembolsar(monto, "Inconsistencia no especificada");
    }
}