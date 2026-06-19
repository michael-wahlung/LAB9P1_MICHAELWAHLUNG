/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9p1_michaelwahlung;

/**
 *
 * @author DELL
 */
public class Soldado {

    String nombre;
    String tipo;
    String habilidad;
    int vida;
    int res;
    int mana;

    public Soldado() {

    }

    public Soldado(String nombre, String tipo,String habilidad, int vida, int res, int mana) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.habilidad=habilidad;
        this.vida = vida;
        this.res = res;
        this.mana = mana;
    }
    
    public String gethabilidad(){
        return habilidad;
    }
    
    public void sethabilidad(String habilidad){
        this.habilidad=habilidad;
    }
    public String getnombre(){
        return nombre;
    }
    
    public void setnombre(String nombre){
        this.nombre=nombre;
    }
    public String gettipo(){
        return tipo;
    }
    
    public void settipo(String tipo){
        this.tipo=tipo;
    }
    
    public int getvida(){
        return vida;
    }
    
    public void setvida(int vida){
        this.vida=vida;
    }
    
    public int getres(){
        return res;
    }
    
    public void setres(int res){
        this.res=res;
    }
    
    public int getmana(){
        return mana;
    }
    
    public void setmana(int mana){
        this.mana=mana;
    }
    
    public String toString(){
        return this.nombre+" "+this.tipo+" "+this.habilidad+" "+this.vida+" "+this.res+" "+this.mana;
    }
}//public class
