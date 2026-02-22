/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domain.Admin;
import domain.Broj;
import forms.FormaServer;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Controller {
    Admin logged;
    List<Admin> admins= new ArrayList();
    List<Broj> brojevi= new ArrayList();
    FormaServer fs; 
    
    private static Controller con;
    public static Controller getCon(){
     if(con == null) con = new Controller();
     return con;
    }
    
    private Controller(){
      Admin a = new Admin("sararah", "sara");
      admins.add(a);
    }

    public Admin getLogged() {
        return logged;
    }

    public void setLogged(Admin logged) {
        this.logged = logged;
    }

    public FormaServer getFs() {
        return fs;
    }

    public void setFs(FormaServer fs) {
        this.fs = fs;
    }
    

    public List<Admin> getAdmins() {
        return admins;
    }

    public void setAdmins(List<Admin> admins) {
        this.admins = admins;
    }

    public List<Broj> getBrojevi() {
        return brojevi;
    }

    public void setBrojevi(List<Broj> brojevi) {
        this.brojevi = brojevi;
    }

    
    public boolean postojiAdmin(String email, String pass) {
       for(Admin a : admins){
         if(a.getEmail().equals(email) && a.getPass().equals(pass)) {
             logged= a;
             return true;}
       }
     
        return false;
    }

    public boolean sadrziListaBr(int vrednost) {
        for(Broj b: brojevi){
          if(b.getVrednost()== vrednost) return true;
        }
        return false;
    }

    public Broj proveriBroj(Broj broj) {
      for (Broj b: brojevi){
        if(b.getKolona()== broj.getKolona() && b.getRed()== broj.getRed()){
          return b;
        }
      }
      return null;
    }

    public void novaIgra() {
      fs.novaIgra();
    }
    
    
}
                    