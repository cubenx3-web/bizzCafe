import javax.security.auth.Refreshable;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;


public class Panel implements ActionListener {

    //Array Panels
    public HashMap<String, JPanel>panel = new HashMap<String, JPanel>();




    //Array Buttons
    public ArrayList<JButton> product = new ArrayList<JButton>();
    public JButton printSubmit = new JButton("Place Order");
    public HashMap<String, Integer> totalTally = new HashMap<String, Integer>();


    //Amount
    public int amount = 0;

    //buttons
    public JButton submit = new JButton("ADD");
    public ButtonGroup group = new ButtonGroup();
    public JRadioButton mpesa = new JRadioButton("Mpesa");
    public JRadioButton cash = new JRadioButton("Cash");

    //panel PB
    public HashMap<String, JLabel> tallyPB = new HashMap<String, JLabel>();
    public HashMap<String, JButton> deselect = new HashMap<String, JButton>();
    public HashMap<String, JLabel> qp = new HashMap<String, JLabel>();

    //labels
    public JLabel total = new JLabel("Total: 0");
    public JLabel clientL = new JLabel("Customer Name: ");
    public JLabel waiterL = new JLabel("Waiters Name: ");
    public JLabel servesL = new JLabel("Service");

    //Panels
    public JPanel cover = new JPanel();
    public JPanel pA = new JPanel();
    public JPanel pA2 = new JPanel();
    public JPanel pA3 = new JPanel();
    public JPanel pB = new JPanel();
    public JPanel pC = new JPanel();
    public JPanel pd = new JPanel();
    public JPanel pE = new JPanel();

   //Externals
    public CafeDataBase cafe = new CafeDataBase();
    public TextArea textField = new TextArea();
    public int snackSize, drinkSize;

    public boolean running = true;
    int w,h,z;

    Panel(int x, int y){
         w= x;
         h=y;
        coverPage (x,y);
    }


    public void coverPage(int x, int y){
        int space = 20;

        //setMenu
        setMenu();

        //NORTH pC panel
        {

            pC.setPreferredSize(new Dimension(150,y));
            pC.setLayout(null);

            mpesa.addActionListener(this);
            cash.addActionListener(this);
            group.add(mpesa);
            group.add(cash);

            clientL.setBounds(988,10,200,30);
            clientL.setFont(new Font("SANS_SERIF",3,14));

            waiterL.setBounds(1000,50,200,30);
            waiterL.setFont(new Font("SANS_SERIF",3,14));

            servesL.setBounds(20,30,200,30);
            servesL.setFont(new Font("SANS_SERIF",0,20));


            mpesa.setBounds(300,10,200,30);
            cash.setBounds(300,50,200,30);


            pC.add(mpesa);
            pC.add(cash);
            pC.add(servesL);
            pC.add(waiterL);
            pC.add(textField.waiter);
            pC.add(clientL);
            pC.add(textField.client_name);

        }


        //Order handling Panel Cover
        {
            cover.setBackground(new Color(0xCCCACA));
            cover.setBounds(0,0,x,y-300);
            cover.setLayout(new BorderLayout(50,10));
            pB.setLayout(new GridLayout(10,1));


            pB.setBackground(new Color(0x4C656464));
            pB.setPreferredSize(new Dimension((x/2)-space,(y/4)));


            pC.setBackground(new Color(0x4C656464, true));
            pC.setPreferredSize(new Dimension(100,100));


            //South Panel
            {
                pE.setPreferredSize(new Dimension(900,500));
                pE.setBackground(new Color(0xFF656464, true));
                pE.setLayout(null);

                total.setFont(new Font("nelly", Font.ITALIC, 16));
                total.setForeground(Color.white);
                total.setBounds(900,5,100,50);


                submit.addActionListener(this);
                submit.setFocusable(false);
                submit.setFont(new Font("nelly",Font.BOLD,16));
                submit.setSize(100,50);
                submit.setBounds(1000,5,100,50);

                printSubmit.addActionListener(this);
                printSubmit.setFocusable(false);
                printSubmit.setFont(new Font("nelly",Font.BOLD,16));
                printSubmit.setSize(100,50);
                printSubmit.setBounds(1150,5,150,50);

                pE.add(total);
                pE.add(submit);
                pE.add(printSubmit);
                pE.setOpaque(true);
            }

            pd.setPreferredSize(new Dimension(space ,y));
        }

        //Adding to Cover
        {
            cover.add(pC, BorderLayout.NORTH);
            cover.add(pE, BorderLayout.SOUTH);
            cover.add(pd, BorderLayout.CENTER);
            cover.add(pA3, BorderLayout.WEST);
            cover.add(pB, BorderLayout.EAST);
        }
    }

    public void setMenu() {
        //CHECK CONNECTION
        int check = 0;
        int space = 20;
        while(check != cafe.check_connection()){
            System.out.println("Connecting To The DataBase...");
        }

        pA3.setVisible(false);
        //Getting Cafe Snacks & Drinks
        {
            cafe.cafeDataBase();

            //Getting Snacks
            for(String i : cafe.snacks){
                product.add(new JButton(i));
            }
            snackSize = product.size();

            //Getting Drinks
            for(String i : cafe.drinks){
                product.add(new JButton(i));
            }
            drinkSize = product.size();

        }

        //Snacks and Drinks Cover
        {
            pA3.setBackground(new Color(0x5A807F7F));
            pA3.setPreferredSize(new Dimension((w/2)-space,(h/5)));
            pA3.setLayout(new BorderLayout());
        }

        //Integrating Snacks
        {
            pA.setBackground(new Color(0x4C656464));
            pA.setPreferredSize(new Dimension(((w / 2) - space) / 2, ((h / 4) - space) / 2));
            pA.setLayout(new GridLayout(drinkSize, 1));

            JLabel snacksHead = new JLabel("SNACKS");
            snacksHead.setFont(new Font("nelly", Font.BOLD, 16));
            snacksHead.setHorizontalAlignment(JLabel.CENTER);
            pA.add(snacksHead);
            for (int j = 0; j < snackSize; j++) {

                product.get(j).setBackground(new Color(0x4C363637));
                product.get(j).setForeground(Color.white);
                product.get(j).setFont(new Font("nelly", Font.ITALIC, 16));
                product.get(j).addActionListener(this);
                product.get(j).setFocusable(false);

                pA.add(product.get(j));
            }
        }

        //Integrating Drinks
        {
            pA2.setBackground(new Color(0x4C656464, true));
            pA2.setPreferredSize(new Dimension(((w / 2) - space) / 2, ((h / 4) - space) / 2));
            pA2.setLayout(new GridLayout(drinkSize,1));
            JLabel drinksHead = new JLabel("DRINKS");
            drinksHead.setFont(new Font("nelly", Font.BOLD, 16));
            drinksHead.setHorizontalAlignment(JLabel.CENTER);
            pA2.add(drinksHead);
            for(int j = snackSize; j<drinkSize; j++){
                product.get(j).setBackground(new Color(0xFF363637));
                product.get(j).setForeground(Color.white);
                product.get(j).setFont(new Font("nelly", Font.ITALIC, 16));
                product.get(j).addActionListener(this);
                product.get(j).setFocusable(false);

                pA2.add(product.get(j));
            }


        }

        pA3.add(pA2, BorderLayout.EAST);
        pA3.add(pA, BorderLayout.WEST);
        pA3.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){

        //add snacks And Drinks
        for(int i =0; i<product.size(); i++){

            if(e.getSource() == product.get(i)){

                String text = product.get(i).getText();
                product.get(i).setEnabled(false);
                tallyPB.put(text,new JLabel(text));
                tallyPB.get(text).setPreferredSize(new Dimension(70,50));

                textField.addFields(text);

                totalTally.put(text, cafe.get_price(text));
                qp.put(text, new JLabel(": "+ (totalTally.get(text) * Integer.parseInt(textField.textField.get(text).getText()))));

                Iterator <String> it = totalTally.keySet().iterator();
                 z = 0;
                String t ;
                if(totalTally.isEmpty()){
                    total.setText("Total: 0");
                }
                else {
                    while (it.hasNext()) {
                        String txt = it.next();
                        int quantity = Integer.parseInt(textField.textField.get(txt).getText());
                        z += (totalTally.get(txt) * quantity);
                        t = "Total: " + z;
                        amount = z;
                        qp.get(txt).setText(": "+(totalTally.get(txt) * Integer.parseInt(textField.textField.get(txt).getText())));
                        total.setText(t);
                    }
                }


                deselect.put(text, new JButton("Deselect"));
                deselect.get(text).addActionListener(this);

                panel.put(text,new JPanel());
                panel.get(text).setPreferredSize(new Dimension(30,20));
                panel.get(text).setBackground(new Color(0x7BEAEEEC, true));
                panel.get(text).setLayout(new FlowLayout(1,10,5));

                panel.get(text).add(tallyPB.get(text));
                panel.get(text).add(textField.textField.get(text));
                panel.get(text).add(qp.get(text));
                panel.get(text).add(deselect.get(text));

                pB.setVisible(false);
                pA.setVisible(false);

                pB.add(panel.get(text));

                pB.setVisible(true);
                pA.setVisible(true);

                System.out.println(text+": has been selected");

            }
        }



        Iterator<String> tallPage = deselect.keySet().iterator();
        //DESELECTING FUNCTIONALITY
        while(tallPage.hasNext()){
            String txt = tallPage.next();
                if(e.getSource()==deselect.get(txt)){
                    pB.setVisible(false);
                    pB.remove(panel.get(txt));

                    running = true;
                    for(int k = 0; k<product.size(); k++){
                        String productText = product.get(k).getText();
                        if(txt.equals(productText)){
                            product.get(k).setEnabled(true);
                            int q = Integer.parseInt(textField.textField.get(txt).getText());

                            qp.remove(txt);
                            totalTally.remove(txt);
                            tallyPB.remove(txt);
                            textField.textField.remove(txt);

                        }

                    }

                    pB.setVisible(true);
                }
        }



        //ACCUMULATION
        if(e.getSource()==submit){

            Iterator <String> it = totalTally.keySet().iterator();
             z = 0;
            String t ;

            pE.setVisible(false);
            if(totalTally.isEmpty()){
                total.setText("Total: 0");
            }
            else{
                while (it.hasNext()){
                    String text = it.next();
                    int quantity = Integer.parseInt(textField.textField.get(text).getText());
                    z+=(totalTally.get(text) * quantity);
                    t = "Total: "+z;
                    qp.get(text).setText(": "+(totalTally.get(text) * Integer.parseInt(textField.textField.get(text).getText())));
                    total.setText(t);
                }
            }


            pE.setVisible(true);

        }


        //ACCUMULATION AND PRINTING RECEIPTS
        if(e.getSource()==printSubmit){

            if(totalTally.isEmpty()){
                total.setText("Total: 0");
                JOptionPane.showMessageDialog(null, "Orders Empty!","Alert", JOptionPane.WARNING_MESSAGE);
            }
            else {

                String txt = "";
                Iterator<String> it = totalTally.keySet().iterator();
                Iterator<String> it2 = tallyPB.keySet().iterator();

                     z = 0;
                    String t;

                    pE.setVisible(false);
                       try {
                           while (it.hasNext()) {
                               String text = it.next();
                               int quantity = Integer.parseInt(textField.textField.get(text).getText());
                               z+=(totalTally.get(text) * quantity);
                               t = "Total: "+z;
                               qp.get(text).setText(": "+(totalTally.get(text) * Integer.parseInt(textField.textField.get(text).getText())));
                               total.setText(t);
                           }
                       }catch(Exception r){
                           pE.setVisible(true);
                        }

                    pE.setVisible(true);


                int i = JOptionPane.showConfirmDialog(null, "Order Complete", "Print Receipt", JOptionPane.YES_NO_OPTION);
                System.out.println("Selection: " + i);

                if (i == 0) {
                    String name;
                    try{
                        while (it2.hasNext()) {
                            name = it2.next();
                            txt += "\n" + tallyPB.get(name).getText() + "  " + textField.textField.get(name).getText() + " x " + cafe.get_price(name);
                            qp.remove(name);
                            totalTally.remove(name);
                            pB.remove(panel.get(name));
                        }
                    }
                    catch(Exception k ){}

                    JOptionPane.showMessageDialog(null, "Generating Receipt", "Order Placed", JOptionPane.INFORMATION_MESSAGE);
                    String sum = total.getText();
                    String waiters_name=textField.waiter.getText(), clients_name = textField.client_name.getText();

                    while(waiters_name.equals("") ){
                        waiters_name = JOptionPane.showInputDialog(null,"Enter Waiters Name ", "Input Missing", JOptionPane.INFORMATION_MESSAGE);
                        System.out.println("Waiters Name: "+ waiters_name);
                        if(waiters_name == null){
                            waiters_name ="";
                        }
                    }
                    String deposit = JOptionPane.showInputDialog(null,"Amount", "Cash", JOptionPane.INFORMATION_MESSAGE);
                    int change = Integer.parseInt(deposit) - z;

                    System.out.println("Deposited cash: "+ change );

                    new PrintReciept(txt, total.getText(), waiters_name, clients_name, change);
                    JOptionPane.showMessageDialog(null, "Complete", "", JOptionPane.INFORMATION_MESSAGE);

                    for (int ip = 0; ip < product.size(); ip++) {
                        product.get(ip).setEnabled(true);
                        String tt = product.get(ip).getText();
                    }
                    textField.client_name.setText("");
                    textField.waiter.setText("");
                    pB.setVisible(false);
                    total.setText("Total: 0");
                    pB.setVisible(true);
                }

            }
        }


        //MODE OF PAYMENT
        if(e.getSource()==mpesa){
            System.out.println(mpesa.getText());
            textField.client_name.setText("Mpesa User");
            textField.client_name.setEnabled(false);
        }
        if(e.getSource()==cash){
            System.out.println(cash.getText());
            textField.client_name.setText("");
            textField.client_name.setEnabled(true);
        }

    }


}