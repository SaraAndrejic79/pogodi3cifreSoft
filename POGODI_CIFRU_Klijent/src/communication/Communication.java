/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class Communication {
     private Socket s;
     Sender sen;
     Receiver rec;
    private static Communication com;
    public static Communication getCom(){
      if(com==null) try {
          com = new Communication();
      } catch (IOException ex) {
          Logger.getLogger(Communication.class.getName()).log(Level.SEVERE, null, ex);
      }
      return com;
    }
     
    private Communication() throws IOException{
       s= new Socket("localhost", 9000);
       sen = new Sender(s);
       rec= new Receiver(s);
    }

    public Socket getS() {
        return s;
    }

    public Sender getSen() {
        return sen;
    }

    public void setSen(Sender sen) {
        this.sen = sen;
    }

    public Receiver getRec() {
        return rec;
    }

    public void setRec(Receiver rec) {
        this.rec = rec;
    }
    
    
    public void closeConn(){
      if(s!=null && !s.isClosed()){
           try {
               s.close();
               System.out.println("Ugasena konekcija");
           } catch (IOException ex) {
               Logger.getLogger(Communication.class.getName()).log(Level.SEVERE, null, ex);
           }
       }
    }
}
