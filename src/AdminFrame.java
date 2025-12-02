import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminFrame implements ActionListener {

    public Variables var = new Variables();
    public JFrame frame = new JFrame("Admin");
    public AdminPanel aPanel = new AdminPanel();

    AdminFrame(){
        frame.setLayout(new BorderLayout());

        int x = var.fWidth, y=var.fHeight;

        var.menu.add(var.waiter);
        var.menu.add(var.admin);
        var.menu.add(var.setMenu);
        var.menu.add(var.changePassword);

        var.home.addActionListener(this);
        var.admin.addActionListener(this);
        var.waiter.addActionListener(this);
        var.setMenu.addActionListener(this);

        frame.setJMenuBar(var.menuBar);
        frame.setSize(x,y);
        frame.getContentPane().setBackground(Color.darkGray);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //ADD TO FRAME
        frame.add(aPanel.cover);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == var.admin){
            System.out.println("updating");

            aPanel.cover.setVisible(false);

            aPanel.cover.remove(aPanel.newMenuPanel);
            aPanel.cover.remove(aPanel.snacksPanel);
            aPanel.cover.add(aPanel.drinksPanel, BorderLayout.WEST);
            aPanel.var.updateButton.setText("UPDATE");
            aPanel.var.snacksR.setVisible(true);
            aPanel.var.drinksR.setVisible(true);

            aPanel.cover.setVisible(true);
        }

        else if(e.getSource()== var.waiter){
            frame.dispose();
            new Frame(true).frame.setVisible(true);
        }

        if( e.getSource() == var.home){
            frame.dispose();
            new HomePage().frame.setVisible(true);
        }

        if(e.getSource() == var.setMenu){

           aPanel.removeAll();

            System.out.println("Adding New Items");
           aPanel.cover.setVisible(false);
           aPanel.cover.remove(aPanel.drinksPanel);
           aPanel.cover.remove(aPanel.snacksPanel);
           aPanel.cover.add(aPanel.newMenuPanel, BorderLayout.WEST);
           aPanel.var.updateButton.setText("ADD TO MENU");
           aPanel.var.snacksR.setVisible(false);
           aPanel.var.drinksR.setVisible(false);
           aPanel.cover.setVisible(true);
           System.out.println("Stocking up adminPan");
        }

    }
}
