/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobdd;

public class Funcion {

    private String idFun;
    private String nombre;
    private String spFun;

    public Funcion(String idFun, String nombre, String spFun) {
        this.idFun = idFun;
        this.nombre = nombre;
        this.spFun = spFun;
    }

    public String getIdFun() {
        return idFun;
    }

    public String getNombre() {
        return nombre;
    }

    // 🔥 ESTE ES EL MÉTODO CLAVE
    public String getSpFun() {
        return spFun;
    }
}
