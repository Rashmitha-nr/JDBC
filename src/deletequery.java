import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class deletequery {
    public static void main(String[] args) throws Exception {
        String sql = "delete from emp where id=6";
        String url = "jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String pw = "Rashmitha@123";

        Connection con = DriverManager.getConnection(url, user, pw);
        Statement st = con.createStatement();
        int row=st.executeUpdate(sql);
        System.out.println("deleted successfully"+" "+row);
    }
}
