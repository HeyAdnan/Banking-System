import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.mysql.cj.protocol.Resultset;

public class User{
    Accountmanager accountManager = new Accountmanager();
    Accounts ac = new Accounts();
    private String email;
    public void register(Connection connection, Scanner sc) throws Exception{
        
        System.out.print("Enter Your Name - > ");
        String fullName = sc.nextLine();
        System.out.print("Enter Your Email - > ");
        this.email = sc.nextLine();
        System.out.print("Enter Your Password - > ");
        String password = sc.nextLine();
        if(userExist(connection,email)){
            System.out.println("User Exist Already");
        }
        else{
            String registerQuery = "INSERT INTO user(full_name, email, password) VALUES(?,?,?);";
            try (PreparedStatement ps1 = connection.prepareStatement(registerQuery);) {
                ps1.setString(1, fullName);
                ps1.setString(2, email);
                ps1.setString(3, password);
                int affectedRows = ps1.executeUpdate(); 
                if (affectedRows > 0) {
                    System.out.println("User Registered Successfully!!!!");
                }
                else{
                    System.out.println("Registration failed!!!!");
                    return;
                }
            } catch (Exception e) {
                System.out.println("Registration failed!!!!");
                e.printStackTrace();
            }
        }
            
            System.out.println();
            login(connection,sc,email, password);
    }

    public String login(Connection connection, Scanner sc ) throws Exception{
        
        System.out.print("Enter Your Email - > ");
        String email = sc.nextLine();
        System.out.print("Enter Password - > ");
        String password = sc.nextLine();
        return login(connection,sc,email,password);
    }

    private String login(Connection connection, Scanner sc,String email, String password) throws Exception{
        long account_number;
        try (PreparedStatement ps2 = connection.prepareStatement("SELECT * FROM user WHERE email = ? AND password = ?;"))
        {
            ps2.setString(1, email);
            ps2.setString(2, password);
            ResultSet rs = ps2.executeQuery();
            if (rs.next()){
                System.out.print("Logging you in.");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(400);
                System.out.print(".");
            }
                System.out.println("User logged in successfully!!!");
                
                if(!ac.account_exists(connection,email)){
                    
                    System.out.println();
                    System.out.println("1. Open new account");
                    System.out.println("2. Exit");
                    System.out.print("Enter Choice - > ");
                    if (sc.nextInt() == 1) {
                        sc.nextLine();
                        account_number = ac.openAccount(connection,sc,email);
                        System.out.println("Your Account Number is " + account_number);
                    }
                    else{
                        sc.nextLine();
                        return null;
                    }
                }
            
                
                account_number = ac.getAccountNumber(connection,email);
                    int choice2 = 0 ;
                    while(choice2 != 5){
                                System.out.println();
                                System.out.println("1. Debit Money");
                                System.out.println("2. Credit Money");
                                System.out.println("3. Transfer Money");
                                System.out.println("4. Check Balance");
                                System.out.println("5. Log Out");
                                System.out.println("Enter your choice: ");
                                choice2 = sc.nextInt();
                                sc.nextLine();
                                switch (choice2) {
                                    case 1:
                                        accountManager.debit_money(connection,sc,account_number);
                                        break;
                                    case 2:
                                        accountManager.credit_money(connection,sc,account_number);
                                        break;
                                    case 3:
                                        accountManager.transfer_money(connection,sc,account_number);
                                        break;
                                    case 4:
                                        accountManager.getBalance(connection,sc,account_number);
                                        break;
                                    case 5:
                                        break;
                                    default:
                                        System.out.println("Enter Valid Choice!");
                                        break;
                                    }
                    }
            }
            else{
                System.out.println("Incorrect email or password");
                return null;

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        return email;
    }

    private boolean userExist(Connection connection ,String email) throws Exception  {
        ResultSet rs = null;
        try (PreparedStatement ps = connection.prepareStatement("SELECT * FROM user WHERE email = ?;");
        ) {
            ps.setString(1, email);
            rs = ps.executeQuery();
            return rs.next();
            
        } catch (Exception e) {
            e.printStackTrace();
        }finally{
            rs.close();
        }
        return false;
    }

}
