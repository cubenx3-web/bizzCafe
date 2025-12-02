public class Main{


    public static void main(String[] args){

        while(true){
        new CafeDataBase().createDatabase();
        int i = new CafeDataBase().check_connection();

        if(i == 0 ){
             HomePage homePage = new HomePage();
             // Frame frame = new Frame();
             // new AdminFrame().frame.setVisible(true);
             // new CafeDataBase().addToMenuDatabase("beverages", "beverage","milk", "50");
             //   System.out.println(new CafeDataBase().testing("MILK"));
             //  new CafeDataBase().deleteItemFromMenu("milk");

            break;
        }
        else{
            System.out.println("Connection Error to Database");
        }
        }
    }



}