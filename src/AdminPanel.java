import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

public class AdminPanel implements ActionListener {

    JPanel cover = new JPanel();
    JPanel drinksPanel = new JPanel();
    JPanel snacksPanel = new JPanel();
    JPanel newMenuPanel = new JPanel();

    HashMap <String, JPanel> dp = new HashMap<String, JPanel>();
    HashMap <String, JPanel> sp = new HashMap<String, JPanel>();
    HashMap <String, JPanel> ap = new HashMap<String, JPanel>();

    HashMap <String, JLabel> drinksLabel = new HashMap<String, JLabel>();
    HashMap <String, JLabel> snacksLabel = new HashMap<String,JLabel>();
    HashMap <String, JTextField> priceField = new HashMap<String, JTextField>();

    HashMap <String, JButton> update = new HashMap<String, JButton>();
    HashMap <String, JButton> remove = new HashMap<String, JButton>();
    HashMap <String, JButton> delete = new HashMap<String , JButton> ();


    JPanel actionPanel = new JPanel();
    JPanel northPanel = new JPanel();
    JPanel southPanel = new JPanel();

    CafeDataBase cafe = new CafeDataBase();

    Variables var = new Variables();
    int x = var.fWidth, y = var.fHeight;

    AdminPanel() {

        int subX = (x / 2) - 20, subY = (y / 2) - 20;

        var.add.addActionListener(this);

        //PANEL LAYOUT
        {
            cover.setLayout(new BorderLayout(10, 10));
            drinksPanel.setLayout(new GridLayout(10, 1));
            snacksPanel.setLayout(new GridLayout(10, 1));
            newMenuPanel.setLayout(null);
            actionPanel.setLayout(new GridLayout(10, 1));
            southPanel.setLayout(null);
        }

        //PANEL BACKGROUND
        {
            cover.setBackground(new Color(0xBDBABA));
        //    newMenuPanel.setBackground(new Color(0x4CEE0D0D, true));
            drinksPanel.setBackground(new Color(0x4C656464, true));
            snacksPanel.setBackground(new Color(0x4C656464, true));
            actionPanel.setBackground(new Color(0x4C656464, true));
            northPanel.setBackground(new Color(0x4C656464, true));
            southPanel.setBackground(new Color(0xFF656464, true));
        }

        //PANEL SIZE
        {
            cover.setPreferredSize(new Dimension(x, y));
            newMenuPanel.setPreferredSize(new Dimension(subX, subY));
            drinksPanel.setPreferredSize(new Dimension(subX, subY));
            snacksPanel.setPreferredSize(new Dimension(subX, subY));
            actionPanel.setPreferredSize(new Dimension(subX, subY));
            northPanel.setPreferredSize(new Dimension(subX, 100));
            southPanel.setPreferredSize(new Dimension(900,100));
        }

        //NORTH PANEL
        {
            northPanel.setLayout(null);

            var.snacksR.addActionListener(this);
            var.drinksR.addActionListener(this);

            //ADD TO NORTH PANEL
            northPanel.add(var.adminL);
            northPanel.add(var.drinksR);
            northPanel.add(var.snacksR);

        }

        //SOUTH PANEL
        {

            var.updateButton.setFocusable(false);
            var.updateButton.addActionListener(this);

            //ADDING TO SOUTH PANEL
            southPanel.add(var.updateButton);
        }

       //WEST PANEL
        {
            cafe.cafeDataBase();
            //DRINKS PANEL
            drinksPanel.add(var.drinkL);
            {
                // GETTING DRINKS
               get_drinks();
            }

            // SNACKS PANEL
            snacksPanel.add(var.snackL);
            {
                // GETTING SNACKS
                get_snacks();
            }

            newMenuPanel.add(var.addPanel);

        }

        // ADD TO COVER
        {
            cover.add(northPanel, BorderLayout.NORTH);
            cover.add(southPanel, BorderLayout.SOUTH);
            cover.add(drinksPanel, BorderLayout.WEST);
            cover.add(actionPanel, BorderLayout.EAST);

        }

    }

    // GETTING DRINKS FUNCTION
    public void get_drinks(){
        System.out.println("Getting Drinks>>> " + cafe.drinks);

        for(String i: cafe.drinks){
            dp.put(i , new JPanel());
            dp.get(i).setLayout(new FlowLayout());
            dp.get(i).setBackground(new Color(0x49210F0F, true));

            drinksLabel.put(i, new JLabel(i));
            priceField.put(i, new JTextField(""+cafe.get_price(i)));
            update.put(i, new JButton("add to updates"));
            delete.put(i, new JButton("DELETE"));


            update.get(i).setFocusable(false);
            delete.get(i).setFocusable(false);
            update.get(i).addActionListener(this);
            delete.get(i).addActionListener(this);


            drinksLabel.get(i).setPreferredSize(new Dimension(150,20));
            priceField.get(i).setPreferredSize(new Dimension(50,20));

            drinksLabel.get(i).setFont(new Font("Nelly", 3,18));
            drinksLabel.get(i).setForeground(Color.WHITE);

            dp.get(i).add(drinksLabel.get(i));
            dp.get(i).add(priceField.get(i));
            dp.get(i).add(update.get(i));
            dp.get(i).add(delete.get(i));

            drinksPanel.add(dp.get(i));

            System.out.println(i);
        }

    }

    //GETTING SNACKS FUNCTION
    public void get_snacks(){

        System.out.println("getting Snacks>>> " + cafe.snacks);
        for(String i: cafe.snacks){
            sp.put(i, new JPanel());
            sp.get(i).setLayout(new FlowLayout());
            sp.get(i).setBackground(new Color(0x49210F0F, true));

            snacksLabel.put(i, new JLabel(i));
            priceField.put(i, new JTextField(""+cafe.get_price(i)));
            update.put(i, new JButton("add to updates"));
            delete.put(i, new JButton("DELETE"));

            update.get(i).setFocusable(false);
            delete.get(i).setFocusable(false);
            update.get(i).addActionListener(this);
            delete.get(i).addActionListener(this);

            snacksLabel.get(i).setPreferredSize(new Dimension(150,20));
            priceField.get(i).setPreferredSize(new Dimension(50,20));

            snacksLabel.get(i).setFont(new Font("Nelly", 3,18));
            snacksLabel.get(i).setForeground(Color.WHITE);

            sp.get(i).add(snacksLabel.get(i));
            sp.get(i).add(priceField.get(i));
            sp.get(i).add(update.get(i));
            sp.get(i).add(delete.get(i));

            snacksPanel.add(sp.get(i));
        }
    }


    //ADDING TO ACTION PANEL FOR UPDATING.
    public void addToActionPanel(String text) {

        drinksPanel.setVisible(false);
        snacksPanel.setVisible(false);
        actionPanel.setVisible(false);

        {
            priceField.get(text).setEnabled(false);
            update.get(text).setEnabled(false);
            update.get(text).setVisible(false);

            remove.put(text, new JButton("remove"));
            remove.get(text).setFocusable(false);
            remove.get(text).addActionListener(this);

            if (dp.containsKey(text)) {
                ap.put(text, new JPanel());
                ap.get(text).setBackground(new Color(0x49210F0F, true));
                ap.get(text).setLayout(new FlowLayout());

                ap.get(text).add(drinksLabel.get(text));
                ap.get(text).add(priceField.get(text));
                ap.get(text).add(remove.get(text));
                actionPanel.add(ap.get(text));
            }
            else {

                ap.put(text, new JPanel());
                ap.get(text).setBackground(new Color(0x49210F0F, true));
                ap.get(text).setLayout(new FlowLayout());

                ap.get(text).add(snacksLabel.get(text));
                ap.get(text).add(priceField.get(text));
                ap.get(text).add(remove.get(text));
                actionPanel.add(ap.get(text));
            }
        }

        drinksPanel.setVisible(true);
        snacksPanel.setVisible(true);
        actionPanel.setVisible(true);
    }

    //DISELECTING UPDATES
    public void removeFromUpdate(String text){

        drinksPanel.setVisible(false);
        snacksPanel.setVisible(false);
        actionPanel.setVisible(false);


        update.get(text).setEnabled(true);
        update.get(text).setVisible(true);
        priceField.get(text).setEnabled(true);

        {
            if (dp.containsKey(text)){

                dp.get(text).add(drinksLabel.get(text));
                dp.get(text).add(priceField.get(text));
                dp.get(text).add(update.get(text));
                drinksPanel.add(dp.get(text));

            }
            else{

                sp.get(text).add(snacksLabel.get(text));
                sp.get(text).add(priceField.get(text));
                sp.get(text).add(update.get(text));
                snacksPanel.add(sp.get(text));
            }
        }

        actionPanel.remove(ap.get(text));
        ap.get(text).remove(remove.get(text));
        ap.remove(text);
        remove.remove(text);

        drinksPanel.setVisible(true);
        snacksPanel.setVisible(true);
        actionPanel.setVisible(true);


        System.out.println("size of Remove-Button: " + remove.size());
    }

    //UPDATE AND DISELECTING ALL
    public void removeAllFromUpdate(){
        Iterator <String> iterate = remove.keySet().iterator();
        String text;
        while(iterate.hasNext()){
            text = iterate.next();
            {
                drinksPanel.setVisible(false);
                snacksPanel.setVisible(false);
                actionPanel.setVisible(false);


                update.get(text).setEnabled(true);
                update.get(text).setVisible(true);
                priceField.get(text).setEnabled(true);
//              ap.get(text).remove(remove.get(text));
                actionPanel.remove(ap.get(text));

                {
                    //DRINKS
                    if (dp.containsKey(text)){
                        dp.get(text).add(drinksLabel.get(text));
                        dp.get(text).add(priceField.get(text));
                        dp.get(text).add(update.get(text));
                        drinksPanel.add(dp.get(text));
                        cafe.updateDatabase("beverages", "beverage", text, priceField.get(text).getText());
                    }

                    //SNACKS
                    else{
                        sp.get(text).add(snacksLabel.get(text));
                        sp.get(text).add(priceField.get(text));
                        sp.get(text).add(update.get(text));
                        snacksPanel.add(sp.get(text));
                        cafe.updateDatabase("snacks", "snacks", text, priceField.get(text).getText());

                    }
                }

                drinksPanel.setVisible(true);
                snacksPanel.setVisible(true);
                actionPanel.setVisible(true);
            }

            System.out.println("Removed: "+text);
        }

    }

    //REMOVE ALL
    public void removeAll(){
        Iterator <String> iterate = remove.keySet().iterator();
        String text;
        while(iterate.hasNext()){
            text = iterate.next();
            {
                drinksPanel.setVisible(false);
                snacksPanel.setVisible(false);
                actionPanel.setVisible(false);


                update.get(text).setEnabled(true);
                update.get(text).setVisible(true);
                priceField.get(text).setEnabled(true);
                actionPanel.remove(ap.get(text));

                {
                    //DRINKS
                    if (dp.containsKey(text)){
                        dp.get(text).add(drinksLabel.get(text));
                        dp.get(text).add(priceField.get(text));
                        dp.get(text).add(update.get(text));
                        drinksPanel.add(dp.get(text));
                    }

                    //SNACKS
                    else{
                        sp.get(text).add(snacksLabel.get(text));
                        sp.get(text).add(priceField.get(text));
                        sp.get(text).add(update.get(text));
                        snacksPanel.add(sp.get(text));
                    }
                }

                drinksPanel.setVisible(true);
                snacksPanel.setVisible(true);
                actionPanel.setVisible(true);
            }

            System.out.println("Removed: "+text);
        }

    }

    //REMOVE NEW ITEM
    public void removeNewItme(String tt){
       cover.setVisible(false);
        var.productTable.get(tt).remove(var.productName.get(tt));
        var.productTable.get(tt).remove(var.newPrice.get(tt));
        var.productTable.get(tt).remove(var.productColumn.get(tt));
        var.productTable.get(tt).remove(var.remove.get(tt));

        var.table.remove(tt);
        var.productName.remove(tt);
        var.productColumn.remove(tt);
        var.newPrice.remove(tt);

        actionPanel.remove(var.productTable.get(tt));
        var.productTable.remove(tt);
        cover.setVisible(true);
    }

    //ADD TO DATABASE MENU
    public void addToDatabaseMenu(){

        System.out.println("Add to database menu");

        Iterator <String> iterator = var.remove.keySet().iterator();
        String text;
        while (iterator.hasNext()){
            text = iterator.next();
            String product = var.productName.get(text).getText();
            String price = var.newPrice.get(text).getText();
            String table = var.table.get(text);
            String column = var.productColumn.get(text).getText();

            removeNewItme(text);
            cafe.addToMenuDatabase(table, column, product,price);
        }




    }

    //DELETE ITEM FROM DATABASE
    public void deleteItem(String product){
        cover.setVisible(false);

        if(sp.containsKey(product)){
            sp.get(product).remove(priceField.get(product));
            sp.get(product).remove(update.get(product));
            sp.get(product).remove(delete.get(product));
            sp.get(product).remove(snacksLabel.get(product));
            snacksLabel.remove(product);
            sp.remove(product);
            cafe.deleteItemFromMenu(product);
        }
        else{
            dp.get(product).remove(priceField.get(product));
            dp.get(product).remove(update.get(product));
            dp.get(product).remove(delete.get(product));
            dp.get(product).remove(drinksLabel.get(product));
            drinksLabel.remove(product);
            dp.remove(product);
            cafe.deleteItemFromMenu(product);
        }

        delete.remove(product);
        update.remove(product);
        priceField.remove((product));

        cover.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == var.snacksR){
            cover.setVisible(false);
            cover.remove(drinksPanel);
            cover.remove(newMenuPanel);
            cover.add(snacksPanel, BorderLayout.WEST);
            cover.setVisible(true);
        }

        else if (e.getSource() == var.drinksR){
            cover.setVisible(false);
            cover.remove(snacksPanel);
            cover.remove(newMenuPanel);
            cover.add(drinksPanel, BorderLayout.WEST);
            cover.setVisible(true);
        }

        //ADDING TO UPDATE TO ACTIONPANEL
        Iterator <String> it = update.keySet().iterator();
        String txt;
        while(it.hasNext()){
            txt = it.next();
            if(e.getSource() == update.get(txt)){
                addToActionPanel(txt);
                break;
            }
        }

        //REMOVING FORM ACTIONPANEL
        Iterator <String> itRemove = remove.keySet().iterator();
        String text;
        while(itRemove.hasNext()){
             text = itRemove.next();
             if(e.getSource() == remove.get(text)){
                 removeFromUpdate(text);
                 break;
             }

        }

        //REMOVE NEW ITEM CHOICE
        Iterator <String> itVarRemove = var.remove.keySet().iterator();
        String tt;
        while(itVarRemove.hasNext()){
            tt = itVarRemove.next();
            if(e.getSource() == var.remove.get(tt)){
                removeNewItme(tt);
                var.remove.remove(tt);
                break;
            }

        }

        //CHANGING PRICE
        if(e.getSource() == var.updateButton){

            if(var.updateButton.getText().equals("UPDATE")){

                if(!remove.isEmpty()){

                    System.out.println("Upating Database");

                    int choice = JOptionPane.showConfirmDialog(null,"Would you like to commit to changes", "Updating Database",JOptionPane.YES_NO_OPTION);

                    if(choice == 0 ){

                        removeAllFromUpdate();
                        remove.clear();
                        System.out.println("Remove: "+ remove.size());
                        JOptionPane.showMessageDialog(null, "Completed", "Adding Items", JOptionPane.PLAIN_MESSAGE);


                    }

                }
                else{
                    JOptionPane.showMessageDialog(null, "NO NEW UPDATE", "UPDATES", JOptionPane.ERROR_MESSAGE);
                }
            }
            else{

                if(!var.remove.isEmpty()){
                    System.out.println("Adding New Items To menu");

                    int choice = JOptionPane.showConfirmDialog(null,"Would you like to add to menu", "New items to Database",JOptionPane.YES_NO_OPTION);

                    if(choice == 0 ){
                        new AdminFrame().frame.dispose();
                        addToDatabaseMenu();
                        var.remove.clear();
                        System.out.println("Remove: "+ var.remove.size());

                     //   new AdminFrame().frame.setVisible(true);
                    }
                }
                else {
                    JOptionPane.showMessageDialog(null, "NO NEW ITEM", "NO ITEMS", JOptionPane.ERROR_MESSAGE);
                }

            }


        }

        //ADDING NEW ITEM TO ACTION PANEL
        if(e.getSource() == var.add){
            System.out.println("Adding product to menu");

            cover.setVisible(false);

            String product = var.product.getText().toUpperCase(Locale.ROOT);
            String price = var.textField.newPrice.getText();
            String table = var.jProductType.getSelectedItem().toString();
            String column;

           if(!(product.isEmpty() || price.isEmpty())){

            int x =   cafe.itemExist(product,"beverages","beverage") + cafe.itemExist(product, "snacks","snacks");
               if(!(var.productTable.containsKey(product) || x>0 )){

                   System.out.println("Product: "+product);
                   var.productTable.put(product, new JPanel());
                   var.productTable.get(product).setLayout(new FlowLayout());

                   var.productName.put(product, new JLabel(product));

                   System.out.println("Price: "+price);
                   var.newPrice.put(product, new JLabel(price));

                   System.out.println("Table: "+table);
                   var.table.put(product, table);
                   if(table.equals("beverages")){
                       column = "beverage";
                   }
                   else{
                       column = "snacks";
                   }
                   System.out.println("Column: "+ column );
                   var.productColumn.put(product, new JLabel(column));
                   var.remove.put(product, new JButton("Remove"));
                   var.remove.get(product).addActionListener(this);


                   var.productTable.get(product).add(var.productName.get(product));
                   var.productTable.get(product).add(var.newPrice.get(product));
                   var.productTable.get(product).add(var.productColumn.get(product));
                   var.productTable.get(product).add(var.remove.get(product));
                   actionPanel.add(var.productTable.get(product));
               }
               else{
                   JOptionPane.showMessageDialog(null, "Item Exists", "repetition",JOptionPane.ERROR_MESSAGE);
               }
           }
           else{
               JOptionPane.showMessageDialog(null, "Missing input", "Error", JOptionPane.ERROR_MESSAGE);
               System.out.println("Input is Empty");
           }
            var.product.setText("");
            var.textField.newPrice.setText("");


            cover.setVisible(true);

        }

        //DELETING SELECT ACTION
        Iterator <String> itDelete = delete.keySet().iterator();
        String t;
        while(itDelete.hasNext()){
            t = itDelete.next();
            if(e.getSource() == delete.get(t)){

                int i = JOptionPane.showConfirmDialog(null, "Do you want to Delete This item", "Delete",JOptionPane.YES_NO_OPTION);
                if (i == 0){
                    deleteItem(t);
                }

                break;
            }

        }
    }
}
