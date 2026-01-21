/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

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
    
    
        Logic MyLogic = new Logic();
        Frame MyFrame = new Frame();
        MyFrame.setVisible(true);
    }

}