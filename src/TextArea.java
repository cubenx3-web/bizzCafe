import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;

public class TextArea  extends JTextField implements KeyListener {

    public HashMap<String, JTextField> textField = new HashMap<String, JTextField>();
    public JTextField client_name = new  JTextField();
    public JTextField waiter = new JTextField();
    public JTextField newPrice = new JTextField();

    TextArea(){
    client_name.setBounds(1100,10,200,30);
    client_name.setFont(new Font("nel",3,16));

    newPrice.addKeyListener(this);
    waiter.setBounds(1100,50,200,30);
    waiter.setFont(new Font("nel",3,16));

    }

    public void addFields(String y){
        textField.put(y, new JTextField("1"));
        textField.get(y).addKeyListener(this);
        textField.get(y).setPreferredSize(new Dimension(20,20));

    }


    @Override
    public void keyTyped(KeyEvent e){

        char c = e.getKeyChar();
        if(!(Character.isDigit(c) || (c == KeyEvent.VK_BACK_SPACE) || (c==KeyEvent.VK_DELETE))
        ){
            e.consume();
        }
    }

    @Override
    public void keyPressed(KeyEvent e){

    }

    @Override
    public void keyReleased(KeyEvent e){

    }
}
