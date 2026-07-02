/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dbconnection;
import dbconnection.DBConnection;
/**
 *
 * @author BENEDICT
 */
public class TestConnection {
    public static void main(String[] args) {
        if(DBConnection.getConnection() != null){
            System.out.println("Connected Successfully");
        }else{
            System.out.println("Connection Failed");
        }
    }
    
}
