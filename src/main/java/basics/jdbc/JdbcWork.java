package basics.jdbc;

import java.sql.*;

/**
 * JDBC end-to-end read: get a {@link java.sql.Connection} from a small {@link DbUtil},
 * prepare a SELECT, iterate the {@link java.sql.ResultSet} with {@code next()}, then close
 * resources in reverse order.
 *
 * <p>NOTE: {@code DbUtil} hard-codes localhost credentials ("postgres"/"pass") and returns
 * null on failure (main would then NPE). Prefer try-with-resources and externalized
 * credentials. Requires a local PostgreSQL with an employees table.
 */
public class JdbcWork {
    public static void main(String[] args) throws SQLException {

        String stmt = "select * from employees";
        Connection con = DbUtil.getConnection("postgres");

        PreparedStatement preparedStatement = con.prepareStatement(stmt);
        ResultSet rs = preparedStatement.executeQuery();//for select

        while (rs.next()) {
            System.out.println(rs.getString("name"));
            //id|name   |department_id|salary|
            //--+-------+-------------+------+
            // 1|Alice  |            1| 70000|
            // 2|Bob    |            1| 75000|
            // 3|Charlie|            2| 60000|
        }
        rs.close();
        preparedStatement.close();
        con.close();

    }

}

class DbUtil {
    public static Connection getConnection(String dbType) {
        if (dbType.equalsIgnoreCase("postgres")) {
            try {
                return DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/postgres",
                        "postgres",
                        "pass"
                );
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } else {
            return null;
        }
    }

}
