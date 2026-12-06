package sn.isi.biblio.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DatabaseConnection {

    // Pour la connexion à la base de données
    private Connection cnx;
    // Pour la préparation des requêtes
    private PreparedStatement pstm;
    // Pour le résultat des requêtes de type SELECT
    private ResultSet rs;
    // Pour le résultat des requêtes de type INSERT, UPDATE, DELETE
    private int ok;

    private void connect() {
        try {
            Properties pro = new Properties();
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            if (input == null) {
                throw new RuntimeException("Fichier db.properties introuvable dans src/main/resources");
            }
            pro.load(input);
            input.close();

            Class.forName("org.postgresql.Driver");
            cnx = DriverManager.getConnection(
                    pro.getProperty("db.url"),
                    pro.getProperty("db.user"),
                    pro.getProperty("db.password")
            );
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors du enlargement de db.properties", e);
        }
    }

    public void initPrepar(String sql) {
        connect();
        try {
            pstm = cnx.prepareStatement(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void initPreparGeneratedKeys(String sql) {
        connect();
        try {
            pstm = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement getPstm() {
        return pstm;
    }

    public Connection getCnx() {
        return cnx;
    }

    public int executeUpdate() {
        try {
            ok = pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ok;
    }

    public ResultSet executeQuery() {
        try {
            rs = pstm.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

    public void closeConnection() {
        try {
            if (rs != null) {
                rs.close();
            }
            if (pstm != null) {
                pstm.close();
            }
            if (cnx != null) {
                cnx.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
