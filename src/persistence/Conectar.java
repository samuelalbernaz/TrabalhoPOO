package persistence;

import java.sql.*;

public class Conectar 
{
    public static Connection conectar() throws SQLException, ClassNotFoundException
    {
        Connection connection = DriverManager.getConnection("jdbc:mariadb://localhost:3306/DB_TRABALHO" +
                "?user=tiago&password=mortalkombat!@#");
        Class.forName("org.mariadb.jdbc.Driver");

        return connection;
    }
}
