
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Contributor
 */
public class InstaPageManager {
    
    //q 4.2
    private Post parray[] = new Post[100];
    private Response rarray[] = new Response[500]; 
    private int postcounter = 0;
    private int responsetype = 0;
    
    //q 4.3
    /*public InstaPageManager(){
        try {
            Scanner fin = new Scanner (new Filereader("data.txt"));
           
        } catch (Exception e) {
        }
    }*/
    
    
    //q4.4
    public String  getallposts(){
        String rstring ="";
        for (int i = 0; i < postcounter; i++) {
          //  rstring = rstring + posts[i].toString() + "\n";
        }
        return rstring;
    }
    
}
