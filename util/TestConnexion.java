
package util;

import java.sql.Connection;

public class TestConnexion {

    public static void main(String[] args) {

        Connection con = Connexion.getConnection();

        if (con != null) {
            System.out.println("Connexion réussie !");
        } else {
            System.out.println("Échec de connexion !");
        }

    }
}
