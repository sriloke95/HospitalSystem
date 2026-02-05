package hospital.management.system;

import java.sql.*;

public class conn {
    public Connection connection;

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", 
                "root",                                
                "gourav"                   
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
