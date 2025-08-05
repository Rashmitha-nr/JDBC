import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insertquery {
    public static void main(String[] args) throws Exception {
        String sql = "insert into emp value(6,'nayana','testing',60000)";
        String url = "jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String pw = "Rashmitha@123";

        Connection con = DriverManager.getConnection(url, user, pw);
        Statement st = con.createStatement();
        int row=st.executeUpdate(sql);
        System.out.println("inserted sucessfully"+" "+row);
    }
}
