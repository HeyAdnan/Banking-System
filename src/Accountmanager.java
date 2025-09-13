import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Accountmanager {

    public void debit_money(Connection connection, Scanner sc, long account_number)throws Exception {
        
        System.out.println("Enter amount too be debited ");
        double debitAmount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter security pin");
        String debitPin = sc.nextLine();
        String debitQuery = "UPDATE account SET balance = balance - ? WHERE account_number = ?;";
        if (account_number != 0) {
            try (PreparedStatement ps1 = connection.prepareStatement(debitQuery);
             PreparedStatement ps2 = connection.prepareStatement("SELECT * FROM account WHERE account_number = ? AND security_pin = ?;")) {
            connection.setAutoCommit(false);
            ps2.setLong(1, account_number);
            ps2.setString(2, debitPin);
            try (ResultSet rs = ps2.executeQuery()) {
                if (rs.next()) {
                double balance = rs.getDouble("balance");
                if (balance >= debitAmount) {
                    ps1.setDouble(1, debitAmount);
                    ps1.setLong(2, account_number);
                    int affectedRows = ps1.executeUpdate();
                    if (affectedRows > 0) {
                        System.out.println(debitAmount+" amount debited from your account");
                        connection.commit();
                        connection.setAutoCommit(true);
                        return;
                    }
                    else{
                        System.out.println("Transaction failed!!!");
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                }
                else{
                    System.out.println("Insufficient Balance!!!");
                    
                }
                }else{
                    System.out.println("Invalid Pin!!!!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    connection.setAutoCommit(true);          
    }

    public void credit_money(Connection connection, Scanner sc, long account_number)throws Exception {
        
        System.out.println("Enter amount too be credited ");
        double creditAmount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter security pin");
        String creditPin = sc.nextLine();
        String creditQuery = "UPDATE account SET balance = balance + ? WHERE account_number = ?;";
        if (account_number != 0) {
            try (PreparedStatement ps1 = connection.prepareStatement(creditQuery);
             PreparedStatement ps2 = connection.prepareStatement("SELECT * FROM account WHERE account_number = ? AND security_pin = ?;")) {
            connection.setAutoCommit(false);
            ps2.setLong(1, account_number);
            ps2.setString(2, creditPin);
            try (ResultSet rs = ps2.executeQuery()) {
                if (rs.next()) {
                    ps1.setDouble(1, creditAmount);
                    ps1.setLong(2, account_number);
                    int affectedRows = ps1.executeUpdate();
                    if (affectedRows > 0) {
                        System.out.println(creditAmount+" amount credited to your account");
                        connection.commit();
                        connection.setAutoCommit(true);
                        return;
                    }
                    else{
                        System.out.println("Transaction failed!!!");
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                
                }else{
                    System.out.println("Invalid Pin!!!!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    connection.setAutoCommit(true);          
        
    }

    public void transfer_money(Connection connection, Scanner sc, long sender_account_number)throws Exception {
        
        System.out.println("Enter Receiver Account Number");
        long receiver_account_number = sc.nextLong();
        System.out.println("Enter Amount");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter Security Pin");
        String sender_pin = sc.nextLine();
        if(sender_account_number != 0 && receiver_account_number !=0){
            try (PreparedStatement ps1 = connection.prepareStatement("SELECT * FROM account WHERE account_number = ? AND  security_pin =?;");)
            {   connection.setAutoCommit(false);
                ps1.setLong(1, sender_account_number);
                ps1.setString(2, sender_pin);
                try(ResultSet rs = ps1.executeQuery()){
                    if (rs.next()){
                        double balance = rs.getDouble("balance");
                        if(balance >= amount){
                        String debitQuery = "UPDATE account SET balance = balance - ? WHERE account_number = ? ;";
                        String creditQuery = "UPDATE account SET balance = balance + ? WHERE account_number = ? ;";
                        try(PreparedStatement ps2 = connection.prepareStatement(debitQuery);
                        PreparedStatement ps3 = connection.prepareStatement(creditQuery)){
                        ps2.setDouble(1, amount);
                        ps2.setLong(2, sender_account_number);
                        ps3.setDouble(1, amount);
                        ps3.setLong(2, receiver_account_number);
                        int affectedRows1 = ps2.executeUpdate();
                        int affectedRows2 = ps3.executeUpdate();
                        if (affectedRows1 > 0 && affectedRows2 > 0) {
                            System.out.println("Transaction Successful");
                            System.out.println("Rs "+amount + " transferred successfully");
                            connection.commit();
                            connection.setAutoCommit(true);
                            return;
                        }
                        else{
                            System.out.println("Transaction Failed");
                            connection.rollback();
                            connection.setAutoCommit(true);
                        }
                        }
                        catch(Exception e){
                            e.printStackTrace();
                        }
                    }
                    else{System.out.println("Insufficient Amount");}
                    }
                    
                    else{
                        System.out.println("Invalid pin");
                    }
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
        else{System.out.println("Invalid Account Number");}
        connection.setAutoCommit(false);
    }

    public void getBalance(Connection connection,Scanner sc, long account_number)throws Exception {
        
        System.out.println("Enter Security Pin");
        String pin = sc.nextLine();
        if(account_number != 0){
        String getQuery = "SELECT balance FROM account WHERE account_number = ? AND security_pin = ?;";
        try(PreparedStatement ps = connection.prepareStatement(getQuery)){
            ps.setLong(1, account_number);
            ps.setString(2, pin);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                double balance = rs.getDouble("balance");
                System.out.println("Balance : "+ balance);
            }
            else{
                System.out.println("Invalid Pin");
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }else{
        System.out.println("Invalid Account Number");
    }
}
    
}
