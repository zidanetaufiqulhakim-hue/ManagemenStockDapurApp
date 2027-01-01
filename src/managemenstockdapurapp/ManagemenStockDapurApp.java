/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package managemenstockdapurapp;

import java.util.ArrayList;

/**
 *
 * @author zhakim
 */
public class ManagemenStockDapurApp {
    public static boolean refreshingTabel = false;
    
    public static ArrayList<String> item = new ArrayList<>();
    public static ArrayList<Integer> jumlahBeli = new ArrayList<>();
    public static ArrayList<Object> satuanUnit = new ArrayList<>();
    public static ArrayList<Boolean> statusKetersediaan = new ArrayList<>();

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*Mput, loginFrame nya panggil di main yaitu di public static void main ini, ini supaya saat pertama kali aplikasinya run,
        yang pertama kali dimunculkan adalah loginFrame nya.
        
        */
        System.out.println("Main is running Sucessfully");
        LoginFrame login = new LoginFrame();
        login.setLocationRelativeTo(null);
        login.setVisible(true);
        
    }
    
}
