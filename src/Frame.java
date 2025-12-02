import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Frame implements ActionListener{

    public JFrame frame = new JFrame("Waiters Corner");
    public Panel panel;
    public Variables var = new Variables();




    Frame(boolean adminAccess){

        int x = var.fWidth, y = var.fWidth;

        frame.setSize(x,y);
        frame.getContentPane().setBackground(Color.darkGray);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel= new Panel(x, y);

        var.home.addActionListener(this);

        System.out.println("Admin Access: " + adminAccess);
        if(adminAccess){
            var.admin.addActionListener(this);
            var.menu.add(var.admin);
            panel.servesL.setText("Admin");
            panel.servesL.setBounds(20,30,200,30);
            panel.servesL.setFont(new Font("SANS_SERIF",1,24));
        }
        frame.setJMenuBar(var.menuBar);

        frame.add(panel.cover);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == var.admin){
            frame.dispose();
            new AdminFrame().frame.setVisible(true);
        }

        if(e.getSource() == var.home){
            frame.dispose();
            new HomePage().frame.setVisible(true);
        }
    }
}
