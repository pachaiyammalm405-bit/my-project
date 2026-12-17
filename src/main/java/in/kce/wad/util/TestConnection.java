
package in.kce.wad.util;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection con = DBUtil.getConnection();

            System.out.println(
                "MySQL Database Connected Successfully!"
            );

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
