import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class CafeDataBase {

    public ArrayList<String> snacks = new ArrayList <String> ();
    public ArrayList<String> drinks = new ArrayList <String>();
    public HashMap<String, Integer> price = new HashMap<String, Integer>();

    String databaseName = "cafe";
    String urlC ="jdbc:mysql://127.0.0.1:3306/";
    String url = "jdbc:mysql://127.0.0.1:3306/"+databaseName;
    String user = "root";
    String password = "";



    public void cafeDataBase(){

        try{
            Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM snacks");

            Statement drinksStatement = conn.createStatement();
            ResultSet resultDrinks  = drinksStatement.executeQuery("SELECT * FROM beverages");

            while(resultSet.next()){
                String a = resultSet.getString("snacks");
                int b = resultSet.getInt("price");

                snacks.add(a);
                price.put(a,b);
            }

            while(resultDrinks.next()){
                String a = resultDrinks.getString("beverage");
                int b = resultDrinks.getInt("price");

                drinks.add(a);
                price.put(a,b);

            }


        }catch (SQLException e){
            e.printStackTrace();
        }

    }

    public void createDatabase() {

            String command ="CREATE DATABASE IF NOT EXISTS "+databaseName;

            System.out.println("Testing function");

            try(Connection conn = DriverManager.getConnection(urlC,user,password);
                Statement statement = conn.createStatement()){

                System.out.println("creating New Database testing");
                statement.executeUpdate(command);
                int sql = statement.executeUpdate(command);
                System.out.println ("Creating new Database tested: "+sql);

            }catch(Exception e){

                e.printStackTrace();
                System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());

            }

            createTables();
            setAdmin();

        }

    public void createTables() {

        String createBeverages =
                "CREATE TABLE IF NOT EXISTS beverages(" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "beverage VARCHAR (225) NOT NULL," +
                        "price VARCHAR (225) NOT NULL" +
                        ");";


        String createSnacks =
                "CREATE TABLE IF NOT EXISTS snacks(" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "snacks VARCHAR (225) NOT NULL," +
                        "price VARCHAR (225) NOT NULL" +
                        ");";

        String createAdmin =
                "CREATE TABLE IF NOT EXISTS admin(" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "admin VARCHAR (225) NOT NULL," +
                        "pass VARCHAR (225) NOT NULL" +
                        ");";



        try(Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement()){

            System.out.println("Creating new database and table testing");

            //SQL COMMANDS
            {
                statement.executeUpdate(createBeverages);
                statement.executeUpdate(createSnacks);
                statement.executeUpdate(createAdmin);
            }

            System.out.println ("Creating new database and table tested: ");

        }catch(Exception e){

            e.printStackTrace();
            System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());

        }

    }

    public void setAdmin(){
        try{
            Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT admin FROM admin ");

            int i = 0;
            while(resultSet.next()){
                String a = resultSet.getString("admin");
                    if(a.equals("Admin")){
                        i = 1;
                        break;
                    }
            }


            if(i==0){
                statement.execute("INSERT INTO ADMIN (admin,pass) VALUES (\"Admin\",\"Admin\")");
            }


        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public int itemExist(String item, String table, String column){


        int confirmation = 0;

        String command ="SELECT "+column+" FROM " +table;

        System.out.println("Confirmation function");

        try(Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement()){

            System.out.println("confirmation item testing");

            ResultSet sql = statement.executeQuery(command);

            while(sql.next()){
                String text = sql.getString(column);
                if(item.equals(text)){
                    confirmation = 1;
                    break;
                }
            }

        }catch(Exception e){

            e.printStackTrace();
            System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());

        }

        return confirmation;
    }

    public int  testing (String item){


        int confirmation = 0;
        String command ="SELECT beverage FROM beverages ";

        System.out.println("Confirmation function");

        try(Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement()){

            System.out.println("confirmation item testing");

            ResultSet sql = statement.executeQuery(command);

            while(sql.next()){
                String text = sql.getString("beverage");
                if(item.equals(text)){
                    confirmation = 1;
                }
            }

        }catch(Exception e){

            e.printStackTrace();
            System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());

        }

            return confirmation;
    }

    public int check_connection(){
      int i = 0;

      try{
          Connection conn = DriverManager.getConnection(url,user,password);
          Statement statement = conn.createStatement();
          ResultSet resultSet = statement.executeQuery("SELECT * FROM snacks");

          Statement drinksStatement = conn.createStatement();
          ResultSet resultDrinks  = drinksStatement.executeQuery("SELECT * FROM beverages");
          i = 0;
      }catch(Exception e){

          JOptionPane.showMessageDialog(null,"DataBase Connection Error", "JDBS",JOptionPane.ERROR_MESSAGE);
          i = 1;
      }
      return i;
    }

    public int get_price(String product){
        int value = 0;
        value = price.get(product);

        return value;
    }

    public int adminAuthentication(String pass){

        int i = 0;

        try{
            Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT pass FROM Admin WHERE admin=\"Admin\"");
            resultSet.next();
           String password = resultSet.getString("pass");
            if (password.equals(pass)){
                i = 0;
            }
            else{
                i = 1;
            }
        }catch(Exception e){

            JOptionPane.showMessageDialog(null,"DataBase Connection Error", "JDBS",JOptionPane.ERROR_MESSAGE);
            i = 1;
        }
        return i;

    }

    public void updateDatabase (String table, String column, String product, String newPrice){

        try{
            System.out.println("Updating testing");
            Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement();
            boolean updateSnacksAndDrinks = statement.execute("UPDATE "+table+" SET price=\""+newPrice+"\" WHERE "+column+"=\""+product+"\"");
            System.out.println ("Updating tested: " + updateSnacksAndDrinks);

           }catch(Exception e){

            e.printStackTrace();
            System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());

        }

    }

    public void addToMenuDatabase(String table, String column, String product, String newPrice) {

        try{
            System.out.println("Adding to DatabaseBaseMenu testing");
            Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement();

            int i = itemExist(product, table,column);
            if(i == 0){
                System.out.println("Doesn't Exists");
                statement.execute("INSERT INTO "+table+" ("+column+",price) VALUES(\""+product+"\",\""+newPrice+"\")");
                System.out.println("Now Exists");
            }
            else{
                JOptionPane.showMessageDialog(null, product+" Exists", "Repetition", JOptionPane.OK_OPTION);
                System.out.println("Already Exists");
            }
            System.out.println ("Stock up tested: " + i);

        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());
        }


    }

    public void deleteItemFromMenu(String product){

            int drinks = itemExist(product,"beverages","beverage");
            int snacks = itemExist(product,"snacks","snacks");

            String delSnack = "DELETE FROM snacks WHERE snacks=\""+product+"\"";
            String delBeverage = "DELETE FROM beverages WHERE beverage=\""+product+"\"";

        try(Connection conn = DriverManager.getConnection(url,user,password);
            Statement statement = conn.createStatement()){

            if(drinks == 1){
                statement.execute(delBeverage);
            }else if(snacks == 1){
               statement.execute(delSnack);
            }
            System.out.println("Deleted Item: "+product);

        }catch(Exception e){

            e.printStackTrace();
            System.out.println("Error Encounterd CafeDatabes: "+e.getMessage());

        }



    }

}
