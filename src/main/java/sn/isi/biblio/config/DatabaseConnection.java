package sn.isi.biblio.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import static sun.awt.FontConfiguration.loadProperties;

public class DatabaseConnection{
      private static final String PROPERTIES_FILE="db.properties";
      private  static final Properties PROPERTIES =loadProperties();
      public  DatabaseConnection(){

      }
      private static Properties loadProperties(){
          Properties props =new Properties();
          try(InputStream input =DatabaseConnection.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)){
            if(input==null){
                throw new IllegalStateException("fichier de configuration introuvalL: "+ PROPERTIES_FILE);
            }
            props.load(input);
            return props ;
          }catch (IOException e){
              throw new IllegalStateException("erreur");
          }

      }
      public static Connection getConnection() throws SQLException{
          String url =PROPERTIES.getProperty("db.url");
          String user =PROPERTIES.getProperty("db.user");
          String password=PROPERTIES.getProperty("db.password");
          if(url==null || url.isBlank() || user==null || user.isBlank()){
              throw new IllegalStateException
              ("les poprietes db.url et db.user doiven etre renseigner "+ PROPERTIES_FILE);
          }
          return DriverManager.getConnection(url.trim(),user.trim(),password);
      }


  }