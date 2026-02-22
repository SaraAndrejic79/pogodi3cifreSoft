/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import communication.Operacije;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import controller.Controller;
import domain.Broj;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class ClientHandlerThread extends Thread{
    
    Socket s;
    Sender sen;
    Receiver rec;
    Controller k;
    public ClientHandlerThread() {
    }

    public ClientHandlerThread(Socket s) {
        this.s = s;
        sen = new Sender(s);
        rec = new Receiver(s);
        k= Controller.getCon();
    }

    @Override
    public void run() {
        try {
             while(!s.isClosed()){
            Request req;
          
                req = (Request) rec.receive();
                if(req == null) break;
                Response res = handleRequest(req);
                sen.send(res);

        }
        } catch (Exception e) {
            System.out.println("Prekinuta konekcija");
        }finally{
          if(s!=null && !s.isClosed()) try {
              s.close();
          } catch (IOException ex) {
              Logger.getLogger(ClientHandlerThread.class.getName()).log(Level.SEVERE, null, ex);
          }
        }
       
    }

    private Response handleRequest(Request req) {
        int op= req.getOp();
        Response res= new Response();
        switch (op) {
            case Operacije.POGODI_BROJ:
                Broj br= k.proveriBroj((Broj) req.getParams());
                res.setResponse(br);
                break;
            case Operacije.VRATI_BROJEVE:
                List<Broj> brojevi = k.getBrojevi();
                res.setResponse(brojevi);
                break;
            case Operacije.NOVA_IGRA:
                k.novaIgra();
                break;
            default:
                throw new AssertionError();
        }
        return res;
    }
    
    
    
    
    
    
}
