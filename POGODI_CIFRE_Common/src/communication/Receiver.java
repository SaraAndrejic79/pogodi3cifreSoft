/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class Receiver {
    Socket s;

    public Receiver() {
    }

    public Receiver(Socket s) {
        this.s = s;
    }

    public Socket getS() {
        return s;
    }
     
    public Object receive() throws IOException{
        ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
        try {
            return ois.readObject();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Receiver.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
}
