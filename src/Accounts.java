import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.mysql.cj.protocol.Resultset;

public class Accounts{

    public long getAccountNumber(Connection connection, String email) {
        String query = "SELECT account_number FROM account WHERE email = ?;";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                return rs.getLong("account_number");
                }
                System.out.println("No account number issued!!!!");
        
        }} catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean account_exists(Connection connection, String email) {
        
        String query = "SELECT * FROM account WHERE email = ?;";

        try (PreparedStatement ps = connection.prepareStatement(query)) 
        {   
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            } 
        
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public long openAccount(Connection connection, Scanner sc, String email) {
        long account_number;
        
            String query1 = "SELECT * FROM user where email = ?;";
            String query2 = "INSERT INTO account(full_name,email,balance,security_pin) VALUES(?,?,?,?)";
            String query3 = "SELECT account_number FROM account WHERE email = ?;";
            try (PreparedStatement ps1 = connection.prepareStatement(query1);
            PreparedStatement ps2 = connection.prepareStatement(query2);
            PreparedStatement ps3 = connection.prepareStatement(query3);
            ) {
                ps1.setString(1, email);
                try(ResultSet rs = ps1.executeQuery()){
                    if(rs.next()){
                        System.out.println("Enter Initial Balance");
                        double balance = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter 4 digit security pin");
                        String securityPin =  sc.nextLine();
                        ps2.setString(1, rs.getString("full_name"));
                        ps2.setString(2, email);
                        ps2.setDouble(3, balance);
                        ps2.setString(4, securityPin);
                        int affectedRows = ps2.executeUpdate();
                        if (affectedRows > 0) {
                            System.out.println("Account Successfully Created");
                            ps3.setString(1, email);
                            try(ResultSet rs1 = ps3.executeQuery()){
                                if(rs1.next()){
                                    account_number = rs1.getLong("account_number");
                                    // System.out.println("Your Account Number is "+account_number);
                                    return account_number;
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return 0;
    }
    

}
