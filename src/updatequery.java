import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class updatequery {
    public static void main(String[] args) throws Exception {
        String sql = "update emp set salary=40000 where id=5";
        String url = "jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String pw = "Rashmitha@123";

        Connection con = DriverManager.getConnection(url, user, pw);
        Statement st = con.createStatement();
        int row= st.executeUpdate(sql);
        System.out.println("updated successfully"+" "+row);
    }
}
