/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author User
 */
public class Sender {
    Socket s;

    public Sender() {
    }

    public Sender(Socket s) {
        this.s = s;
    }

    public Socket getS() {
        return s;
    }
    
    public void send(Object obj) throws IOException{
        ObjectOutputStream oos= new ObjectOutputStream(s.getOutputStream());
        oos.writeObject(obj);
        oos.flush();
    
    }
}
