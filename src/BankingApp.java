import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class BankingApp {
    
    private static final String URL = "jdbc:mysql://localhost:3306/banking";
    private static final String USER = "root";
    private static final String PASS = "*******";// enter your password

    public static void main(String[] args) {
        User user = new User();
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Drivers Loaded Successfully");
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        }   
        try(Connection connection = DriverManager.getConnection(URL, USER, PASS); Scanner sc = new Scanner(System.in);
            ){
            System.out.println("Banking System!!!!");
            while (true) {
                System.out.println("Choose one option");
                System.out.println("****Main Menu*****");
                System.out.println("1-> Register");
                System.out.println("2-> Login");
                System.out.println("3-> Exit");
                
                int inp = sc.nextInt();
                sc.nextLine();

                switch (inp) {
                    case 1:
                        user.register(connection, sc);
                        break;
                    case 2:
                        user.login(connection, sc);
                        break;
                    case 3:
                        System.out.print("Exiting.");
                        for(int i = 0; i < 5 ; i++){
                            Thread.sleep(400);
                            System.out.print(".");
                        }
                        return;
                    default:
                        System.out.println("Invalid Input!!!");
                        break;
                }
            }
            
        }
        catch(Exception e){ e.printStackTrace();}
    }
}
