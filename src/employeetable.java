import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class employeetable {
    public static void main(String[] args) throws Exception {
                String sql="select * from emp";
                String url="jdbc:mysql://localhost:3306/employee";
                String user="root";
                String pw="Rashmitha@123";

                Connection con= DriverManager.getConnection(url,user,pw);
        Statement st=con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()) {
                Integer id=rs.getInt(1);
                String name=rs.getString(2);
                String department=rs.getString(3);
                float salary=rs.getFloat(4);
                System.out.println(id+" "+name+" "+department+" "+salary);
            }


            }
        }


