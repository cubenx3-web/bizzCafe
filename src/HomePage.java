import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomePage implements ActionListener {

    JFrame frame = new JFrame("Home Page");
    Variables var = new Variables();

    JPanel cover = new JPanel();
    JPanel panel = new JPanel();
    JPanel adminPanel = new JPanel();
    JPanel servicePanel = new JPanel();
    boolean adminAccess;
    ImageIcon cup = new ImageIcon("cup2.jpg");


    JButton administrator = new JButton("Admin");
    JButton serviceSide = new JButton("Service");

    HomePage() {
        int x = var.fWidth, y = var.fWidth;

        frame.setSize(x,y);
        frame.getContentPane().setBackground(Color.darkGray);

        frame.setLayout(null);
        panel.setLayout(new FlowLayout());
        cover.setLayout(null);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cover.setBackground(new Color(0x293941));
        panel.setBackground(new Color(0x1BAEAEDC, true));
        adminPanel.setBackground(new Color(0x00618E3, true));
        servicePanel.setBackground(new Color(0x00618E3, true));

        cover.setBounds(0,0,x,y);
        panel.setBounds((x-400)/2,(y-150)/4,400,100);
        adminPanel.setPreferredSize(new Dimension(150,70) );
        servicePanel.setPreferredSize(new Dimension(150,70) );

        administrator.setPreferredSize(new Dimension(130,60));
        serviceSide.setPreferredSize(new Dimension(130,60));

        administrator.setFocusable(false);
        serviceSide.setFocusable(false);

        administrator.addActionListener(this);
        serviceSide.addActionListener(this);

        administrator.setFont(new Font("Scan",3,18));
        serviceSide.setFont(new Font("Scan",3,18));

        adminPanel.add(administrator);
        servicePanel.add(serviceSide);

        panel.add(adminPanel);
        panel.add(servicePanel);

        cover.add(panel);
        cover.add(var.wallpaper);

        frame.add(cover);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == administrator){
            var.varAuthentication();
            frame.dispose();

        }
        if(e.getSource() == serviceSide){
            frame.dispose();
            adminAccess = false;
            new Frame(false).frame.setVisible(true);
        }
    }
}
