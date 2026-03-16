/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package icetask2;

import javax.swing.JOptionPane;
public class Icetask2 {

    
    
    public static void main(String[] args) {
       
        int hoursParked = Integer.parseInt(JOptionPane.showInputDialog("Enter the numbers you parked you vehicle:"));
        double discountPer = Double.parseDouble(JOptionPane.showInputDialog("Enter the level of percenatge for you :"));
        double vatPerc = Double.parseDouble(JOptionPane.showInputDialog("The VAT percentage amounts to: "));
        
          // Call overloaded methods
       calculateParkingfee();
        calculateParkingfee(hoursParked);
        calculateParkingfee(hoursParked, discountPer);
        calculateParkingfee(hoursParked, discountPer, vatPerc);
    }
    public static void calculateParkingfee(){
       System.out.println("The cost of parking for 1 hour is R10"); 
    }
    
    public static void calculateParkingfee(int hrs){
       int total = hrs * 10;
       System.out.println("The total number hours amounts to R " + total);
    }
    
    public static void calculateParkingfee(int hrs, double discount){
      int total = hrs * 10;
      double discounted = (total % 100) * discount;
      double discountFee = total - discount ;
    }
    
   public static void calculateParkingfee(int hrs, double discount, double vat){

    int total = hrs * 10;

    double discounted = total * (discount/100);
    double discountFee = total - discounted;

    double vatAdded = discountFee * (vat /100);
    double lastVatAdded = discountFee + vatAdded;

    System.out.println("Parking fee after VAT: R" + lastVatAdded);
}
    
        
    }


