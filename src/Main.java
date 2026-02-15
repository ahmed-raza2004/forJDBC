import java.sql.*;

public class Main{
    public static void main(String[] args) throws Exception {
        String url = "jdbc:postgresql://localhost:5432/Tables";
        String username = "postgres" ;
        String password = "2004";
        String sql = "select * from Employee";
        Connection con = DriverManager.getConnection(url,username,password);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while(rs.next()){
            String name = rs.getInt(1)+" : "+rs.getString(2);
            System.out.println(name);
        }
        con.close();
        st.close();

    }
}