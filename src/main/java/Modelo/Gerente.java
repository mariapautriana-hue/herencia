/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author usuario
 */
public class Gerente extends Empleado {

    private final double bono;

    public Gerente(String nombre, double salarioBase, double bono) {

        super(nombre, salarioBase);//herencia del constructor
        this.bono = bono;
    }

    @Override 
    public double calcuclarPago() {
        return salarioBase + bono; 
    }

}
