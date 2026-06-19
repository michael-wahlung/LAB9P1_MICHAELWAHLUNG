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
                                int pos = Integer.parseInt(JOptionPane.showInputDialog(imprimir(soldado) + "\nIngrese la posicion de el elemento a modificar: ")) - 1;
                                modificar(pos, soldado);
                                break;
                            case 3:
                                pos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion de el elemento a modificar: ")) - 1;
                                soldado.remove(pos);
                                break;
                            case 4:
                                JOptionPane.showMessageDialog(null, impresion(soldado));
                                break;
                            default:
                                JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
                        }
                    }
                    break;
                case 2:
                    char[] zombies = new char[3];
                    zombies[0] = 'H';
                    zombies[1] = 'Z';
                    zombies[2] = 'M';
                    int tamano = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el tamano de la matriz: "));
                    while (tamano < 3 || tamano > 6) {
                        tamano = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un valor valido (3-6)"));
                    }
                    char[][] mat = llenarMatriz(zombies, tamano);
                    String texto=mostrarMatriz(mat);
                    JOptionPane.showMessageDialog(null, texto);
                    apocalipsis(mat);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Ingrese una opcion valida");
            }//switch
        } while (opcionmenu != 0);
    }//main

    public static void llenarsoldado(ArrayList<Soldado> soldado) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre de su guerrero: ");
        String tipo = JOptionPane.showInputDialog("Ingrese el tipo de su guerrero: ");
        String habilidad = JOptionPane.showInputDialog("Ingrese la habilidad de su guerrero: ");
        int vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        while (vida < 1 || vida > 150) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
            vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        }
        int res = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la resistencia de su guerrero: "));
        while (res < 1 || res > 100) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-100)");
            res = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la resistencia de su guerrero: "));
        }
        int mana = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mana de su guerrero: "));
        while (mana < 1 || mana > 100) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-100)");
            mana = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mana de su guerrero: "));
        }
        Soldado temp = new Soldado(nombre, tipo, habilidad, vida, res, mana);
        soldado.add(temp);
    }//llenado soldado

    public static String impresion(ArrayList<Soldado> soldado) {
        String texto = "";
        for (int i = 0; i < soldado.size(); i++) {
            texto += (i + 1) + "Nombre: " + soldado.get(i).getnombre();
            texto += " tipo: " + soldado.get(i).gettipo();
            texto += " habilidad: " + soldado.get(i).gethabilidad();
            texto += " vida: " + soldado.get(i).getvida();
            texto += " resistencia: " + soldado.get(i).getres();
            texto += " mana: " + soldado.get(i).getmana() + "\n";
        }
        return texto;
    }//imprimir lista

    public static void modificar(int pos, ArrayList<Soldado> soldado) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre de su guerrero: ");
        String tipo = JOptionPane.showInputDialog("Ingrese el tipo de su guerrero: ");
        String habilidad = JOptionPane.showInputDialog("Ingrese la habilidad de su guerrero: ");
        int vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        while (vida < 1 || vida > 150) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-150)");
            vida = Integer.parseInt(JOptionPane.showInputDialog("Ingrese los puntos de vida de su guerrero: "));
        }
        int res = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la resistencia de su guerrero: "));
        while (res < 1 || res > 100) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-100)");
            res = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la resistencia de su guerrero: "));
        }
        int mana = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mana de su guerrero: "));
        while (mana < 1 || mana > 100) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor adecuado (1-100)");
            mana = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mana de su guerrero: "));
        }
        soldado.get(pos).setnombre(nombre);
        soldado.get(pos).settipo(tipo);
        soldado.get(pos).setvida(vida);
        soldado.get(pos).setres(res);
        soldado.get(pos).sethabilidad(habilidad);
        soldado.get(pos).setmana(mana);
        JOptionPane.showMessageDialog(null, "El soldado modifico termino en: \n" + imprimir(soldado));
    }

    public static String imprimir(ArrayList<Soldado> soldado) {
        String texto = "";
        for (int i = 0; i < soldado.size(); i++) {
            texto += (i + 1) + "-" + soldado.get(i).getnombre() + "-";
            texto += soldado.get(i).gettipo() + "-";
            texto += soldado.get(i).gethabilidad() + "-\n";
        }

        return texto;
    }

    public static char[][] llenarMatriz(char[] zombies, int tamano) {
        char[][] mat = new char[tamano][tamano];
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = zombies[r.nextInt(0, 2)];
            }
        }
        return mat;
    }

    public static void apocalipsis(char[][] mat) {
        int cont1 = 0;
        int cont2 = 0;
        while (cont1 != cont2) {
            cont1 = cont2;
            for (int i = 0; i < mat.length; i++) {
                for (int j = 0; j < mat[i].length; j++) {
                    if (mat[i][j] == 'H') {
                        if (mat[i + 1][j] == 'Z' && i != mat.length - 1) {
                            mat[i][j] = 'Z';
                            cont1 += 1;
                        }
                        if (mat[i][j - 1] == 'Z' && j != 0) {
                            mat[i][j] = 'Z';
                            cont1 += 1;
                        }
                        if (mat[i][j + 1] == 'Z' && j != mat.length - 1) {
                            mat[i][j] = 'Z';
                            cont1 += 1;
                        }
                        if (mat[i - 1][j] == 'Z' && i != 0) {
                            mat[i][j] = 'Z';
                            cont1 += 1;
                        }
                    }

                }
            }

        }
        boolean siono=true;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                if (mat[i][j]=='H') {
                    siono=true;
                }else{
                    siono=false;
                }
            }
        }
        if (siono) {
            JOptionPane.showMessageDialog(null, "Los Humanos ganan! \n"+mostrarMatriz(mat));
        }else{
            JOptionPane.showMessageDialog(null, "Los zombies ganan! \n"+mostrarMatriz(mat));
        }
    }

    public static String mostrarMatriz(char[][] mat) {
        String texto = "";
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                texto += "[" + mat[i][j] + "]";
            }
            texto += "\n";
        }
        return texto;
    }
}//public class
