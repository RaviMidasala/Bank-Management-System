package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter; 

public class Transaction implements Serializable{
    private String type;
    private double amount;
    private LocalDateTime dateTime;
    Transaction(String type,double amount,LocalDateTime dateTime){
        this.type=type;
        this.amount=amount;
        this.dateTime=dateTime;
    }
    public String toString(){
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-mm-yyyy HH:mm:ss");
        return type+" | ₹"+amount+" |"+dateTime.format(formatter);
    }
}
