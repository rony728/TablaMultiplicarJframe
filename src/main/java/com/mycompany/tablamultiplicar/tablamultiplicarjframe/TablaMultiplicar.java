/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tablamultiplicar.tablamultiplicarjframe;

/**
 *
 * @author Rony Turcios
 */

public class TablaMultiplicar {
private int numero;

public TablaMultiplicar() {}

public TablaMultiplicar(int numero)
{
    this.numero = numero;
}
    public int getNumero() {
    return numero;
}

public void setNumero(int numero) {
this.numero = numero;
}

public String generarTabla()
{
String tabla = "";

for(int i = 1; i <= 10; i++)
    {
    tabla = tabla + numero + " x " + i + " = "
     + (numero * i) + "\n";
    }

   return tabla;
}
}