/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstractclas;

/**
 *
 * @author Obne
 */
public abstract class SegiEmpat2 extends BangunDatar {
public int panjang, lebar;

@Override
public void hitungLuas(){
    this.luas = panjang*lebar;
    
}

@Override
public void hitungKeliling(){
    this.keliling = (2*panjang) + 2*lebar;
}
}