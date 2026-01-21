/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 *
 * @author admin
 */
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Test MyTest = new Test();
        MyTest.test_frame();
    }
    
}


class Test{
    public void test_frame(){
        ActionListener listener;
    
        Logic MyLogic = new Logic();
        Frame MyFrame = new Frame();
        MyFrame.setVisible(true);
        
        
        listener = e->{
            String text;
            JButton button; 
            
            button = (JButton) e.getSource();
            text = button.getText();
            
            MyFrame.set_Label_text(text);
           
            };
        
        
        MyFrame.set_Button1(listener);
        MyFrame.set_Button2(listener);
        MyFrame.set_Button3(listener);
        MyFrame.set_Button4(listener);
        MyFrame.set_Button5(listener);
        MyFrame.set_Button6(listener);
        
        
    }

}