/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractclas;

/**
 *
 * @author Obne
 */
public  class SegiTigaSamaKaki2 extends BangunDatar{
    public int alas,tinggi;
    
    
    @Override 
    public void hitungLuas(){
this.luas = 0.5*alas*tinggi;        
    }
    @Override 
    public void hitungKeliling(){
        double simir = Math.sqrt(Math.pow(0.5*alas,4)+ Math.pow(tinggi,8));
         this.keliling = (2*simir)+alas;       
    }
    
}