import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class Variables implements ActionListener {

    public int fWidth =1366, fHeight = 768;
    public int wX = 1366, hY = 780;
    public ImageIcon toggle = new ImageIcon("menu bar.png");
    JMenuItem home = new JMenuItem("Home");
    JMenuItem admin = new JMenuItem("Update");
    JMenuItem waiter = new JMenuItem("Service");
    JMenuItem changePassword = new JMenuItem("Change Password");
    JMenuItem setMenu = new JMenuItem("Add to Menu");

    JMenuBar menuBar = new JMenuBar();
    JMenu menu = new JMenu();
    int count = 0;

    ImageIcon image = new ImageIcon("cup2.jpg");
    JLabel wallpaper = new JLabel(image);
    JFrame frame = new JFrame("Admin");
    JPasswordField passwordField  = new JPasswordField();
    JLabel passLabel = new JLabel("Enter Password: ");
    JButton logButton = new JButton("Login");

    ButtonGroup buttonGroup = new ButtonGroup();
    JRadioButton drinksR = new JRadioButton("Drinks");
    JRadioButton snacksR = new JRadioButton("Snacks");

    JLabel adminL = new JLabel("Admin");
    JLabel snackL = new JLabel("SNACKS");
    JLabel drinkL = new JLabel("DRINKS");

    String [] beverageAndsnacks ={"beverages","snacks"};

    TextArea textField = new TextArea();
    JComboBox jProductType = new JComboBox(beverageAndsnacks);
    JTextField product = new JTextField();
    JLabel productL = new JLabel("Item: ");
    JLabel priceL = new JLabel("Price: ");
    JLabel type = new JLabel("Type: ");
    JButton add = new JButton("ADD");
    JPanel addPanel = new JPanel();

    HashMap <String, JLabel> productName = new HashMap<String, JLabel>();
    HashMap <String, String> table = new HashMap<String, String>();
    HashMap <String, JLabel> productColumn = new HashMap<String, JLabel>();
    HashMap <String, JLabel> newPrice = new HashMap<String, JLabel>();
    HashMap <String, JPanel> productTable = new HashMap<String, JPanel>();
    HashMap <String, JButton> remove = new HashMap<String, JButton>();


    JButton updateButton = new JButton("UPDATE");


    Variables(){
        menu.setIcon(toggle);
        menu.add(home);
        menuBar.add(menu);

        product.setPreferredSize(new Dimension(150,30));
        textField.newPrice.setPreferredSize(new Dimension(50,30));
        add.setPreferredSize(new Dimension(70, 30));

        product.setFont(new Font("scan", Font.ITALIC, 20));
        textField.newPrice.setFont(new Font("scan", Font.ITALIC, 18));
        productL.setFont(new Font("scan", 3, 18));
        priceL.setFont(new Font("scan", 3, 18));
        type.setFont(new Font("scan", 3, 18));
        add.setFont(new Font("scan", 3, 12));


        jProductType.addActionListener(this);

        addPanel.setBounds(0,100,700,50);
        addPanel.setLayout(new FlowLayout(10,20,5));
        addPanel.add(productL);
        addPanel.add(product);
        addPanel.add(priceL);
        addPanel.add(textField.newPrice);
        addPanel.add(type);
        addPanel.add(jProductType);
        addPanel.add(add);

        wallpaper.setBounds(0,0,wX,hY);

        adminL.setBounds(20,30,200,30);
        adminL.setFont(new Font("SANS_SERIF",1,24));

        drinksR.setBounds(300,10,200,30);
        snacksR.setBounds(300,40,200,30);

        drinksR.setFont(new Font("SANS_SERIF",3,14));
        snacksR.setFont(new Font("SANS_SERIF",3,14));

        drinksR.setFocusable(false);
        snacksR.setFocusable(false);

        drinkL.setFont(new Font("SANS_SERIF",2,20));
        snackL.setFont(new Font("SANS_SERIF",2,20));

        drinkL.setHorizontalAlignment(JLabel.CENTER);
        snackL.setHorizontalAlignment(JLabel.CENTER);

        buttonGroup.add(drinksR);
        buttonGroup.add(snacksR);

        updateButton.setFocusable(false);
        updateButton.setFont(new Font("nelly",Font.BOLD,16));
        updateButton.setBounds(1150,5,150,50);
    }

    //ADMIN AUTHENTICATION
    public void varAuthentication(){
        int i = 0;

        frame.setPreferredSize(new Dimension(400,100));
        frame.setLayout(new FlowLayout());
        frame.setLocation(fWidth/3,fHeight/4);
        frame.setDefaultCloseOperation(2);
        frame.pack();

        passwordField.setPreferredSize(new Dimension(100,30));
        logButton.addActionListener(this);

        frame.add(passLabel);
        frame.add(passwordField);
        frame.add(logButton);
        frame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == logButton){

            String pass = passwordField.getText();
            int i = new CafeDataBase().adminAuthentication(pass);
            count ++;
            if(i == 0){
                frame.dispose();
                count = 0;
                new AdminFrame().frame.setVisible(true);
            } else if (i == 1) {

                if(count >2){
                    JOptionPane.showMessageDialog(null, "Limit Has Been Reached", "Invalid Password",JOptionPane.ERROR_MESSAGE);
                    count  = 0;
                    new HomePage().frame.setVisible(true);
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(null,"Invalid Password", "Invalid Password",JOptionPane.ERROR_MESSAGE);
                }

            }

        }

        if(e.getSource() == jProductType){
            System.out.println(jProductType.getSelectedItem());
        }

    }
}
