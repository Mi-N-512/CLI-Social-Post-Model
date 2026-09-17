/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Contributor
 */
public class Post {
    //q2
    private int id;
    private String user;
    private String postcontent;
    private String postdatetime;
    
    //q2.3

    public Post(int id1, String user1, String postcontent1, String postdatetime1) {
        this.id = id1;
        this.user = user1;
        this.postcontent = postcontent1;
        this.postdatetime = postdatetime1;
    }
    // q2.4

    public int getPostID() {
        return id;
    }
    
    //q 2.5

    @Override
    public String toString() {
        return postdatetime + " " + user + " posted, " + postcontent;
    }
    
    
    
}
