/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab9p1_michaelwahlung;

import javax.swing.JOptionPane;
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

/**
 *
 * @author DELL
 */
public class Lab9P1_MichaelWahlung {

    static Scanner sc = new Scanner(System.in);
    static Random r = new Random();
    static ArrayList<Soldado> soldado = new ArrayList<Soldado>();
    Soldado t = new Soldado();

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opcionmenu = 1;
        do {
            opcionmenu = Integer.parseInt(JOptionPane.showInputDialog("Opcion 1 - Batallon del elden lord \nOpcion 2 - Dawn of the dead \nIngrese la opcion deseada: ;"));
            switch (opcionmenu) {
                case 1:
                    int opcionsoldado = 1;
                    while (opcionsoldado != 0) {
                        opcionsoldado = Integer.parseInt(JOptionPane.showInputDialog("CREADOR DE PERSONAJES \n1-Crear personaje \n2-Modificar personaje \n3-Eliminar personaje \n4-Listar Personajes \n0-Salir \n"));
                        switch (opcionsoldado) {
                            case 1:
                                llenarsoldado(soldado);
                                break;
                            case 2:
                                modificar(soldado);
                                break;
                            case 3:
                                eliminar(soldado);
                                break;
                            case 4:
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
                        }
                    }
                    break;
                case 2:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
            }//switch
        } while (opcionmenu != 0);
    }//main

    public static void llenarsoldado(ArrayList<Soldado> soldado) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre de su guerrero: ");
        String tipo = JOptionPane.showInputDialog("Ingrese el tipo de su guerrero: ");
        int vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        while (vida < 1 || vida > 150) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
            vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        }
        int res = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la resistencia de su guerrero: "));
        while (vida < 1 || vida > 100) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
        }
        int mana = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mana de su guerrero: "));
        while (vida < 1 || vida > 100) {
            JOptionPane.showMessageDialog(null, "ingrese un valor valido");
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
        }
        Soldado temp = new Soldado(nombre, tipo, vida, res, mana);
        soldado.add(temp);
    }//llenado soldado

    public static void imprimirlista(ArrayList<Soldado> soldado) {
        String texto = "";
        for (int i = 0; i < soldado.size(); i++) {
            texto = soldado.get(i) + "\n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }//imprimir lista
    
    public static void modificar(ArrayList<Soldado> soldado){
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre de su guerrero: ");
        String tipo = JOptionPane.showInputDialog("Ingrese el tipo de su guerrero: ");
        int vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        while (vida < 1 || vida > 150) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
            vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        }
        int res = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la resistencia de su guerrero: "));
        while (vida < 1 || vida > 100) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
        }
        int mana = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mana de su guerrero: "));
        while (vida < 1 || vida > 100) {
            JOptionPane.showMessageDialog(null, "ingrese un valor valido");
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
        }
        Soldado temp = new Soldado(nombre, tipo, vida, res, mana);
        soldado.add(temp);
    }
}//public class
