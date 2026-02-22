/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class ServerThread extends Thread{
    
    ServerSocket ss;
    List<ClientHandlerThread> clients;

    public ServerThread() throws IOException {
      ss= new ServerSocket(9000);
      clients= new ArrayList<>();
    }

    @Override
    public void run() {
       while(!ss.isClosed()){
           try {
               Socket s = ss.accept();
               ClientHandlerThread cl= new ClientHandlerThread(s);
               cl.start();
               clients.add(cl);
               System.out.println("Client connected");
           } catch (IOException ex) {
               if (ss.isClosed()) {
                    System.out.println("Server zaustavljen.");
                } else {
                    Logger.getLogger(ServerThread.class.getName()).log(Level.SEVERE, null, ex);
                }
           }
          
       
       }
    }

    public void closeCon() {
           if(ss!=null && !ss.isClosed()){
               try {
                   ss.close();
               } catch (IOException ex) {
                   Logger.getLogger(ServerThread.class.getName()).log(Level.SEVERE, null, ex);
               }
           }
    }
    
    
    
    
}
