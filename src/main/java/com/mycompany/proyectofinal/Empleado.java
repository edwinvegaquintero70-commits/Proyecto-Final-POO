/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofinal;

/**
 *
 * @author ASUS
 */
public abstract class Empleado {
    
   protected String Nombre;
   protected String Cargo;
   protected double SueldoBase;
   protected int HorasExt;

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setCargo(String Cargo) {
        this.Cargo = Cargo;
    }

    public void setSueldoBase(double SueldoBase) {
        this.SueldoBase = SueldoBase;
    }

    public void setHorasExt(int HorasExt) {
        this.HorasExt = HorasExt;
    }

    
    
    public String getNombre() {
        return Nombre;
    }

    public String getCargo() {
        return Cargo;
    }

    public double getSueldoBase() {
        return SueldoBase;
    }

    public int getHorasExt() {
        return HorasExt;
    }
    
    public double CalcularPaHext(){
        
       return HorasExt * 35000;
        
    }
    
   
   public double CalcularSalarioB(){
       
       return SueldoBase + CalcularPaHext();
       
   }
   
   public double SeguridadS(){
       
       return SueldoBase * 0.04;
       
   }
   
   public abstract double Retencion (); 
       
       
   public double CalcularDescTotal (){
       
       return Retencion() + SeguridadS();
       
   } 
   
   public double CalcularSalarioN(){
       
       return CalcularSalarioB() - CalcularDescTotal();
       
   }
    
}
