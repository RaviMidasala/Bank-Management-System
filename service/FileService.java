package service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import model.BankAccount;

public class FileService {
    private static final String FILE="D:\\Java Projects\\BankManagementSystem\\account.dat";
    public static void save(ArrayList<BankAccount> accounts){

        try{
            ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(FILE));
            oos.writeObject(accounts);
            oos.close();
            
        }catch(Exception e){
            System.out.println("An Error Occured While saving the File");
            e.printStackTrace();
        } 
    }
    @SuppressWarnings("uncheked")
    public static ArrayList<BankAccount> load( ){

        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE));
            ArrayList<BankAccount> accounts=(ArrayList<BankAccount>)ois.readObject( );
            ois.close();
            return accounts;
            
        }catch(Exception e){
            return new ArrayList<>();
        } 
    }
}

