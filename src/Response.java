/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Contributor
 */
public class Response {

    //q 3.2
    private int postid;
    private String user;
    private String comment;
    private String responsedatetime;
    private int responsetype;

    //q 3.3
    public static final int RESPONNSE_LIKE = 1;
    public static final int RESPONNSE_COMMENT = 2;
    public static final int RESPONNSE_DISLIKE = 3;
    public static final int RESPONNSE_LOVE = 4;

    //q 3.4
    public Response(int postid1, String user1, String comment1, String responsedatetime1, int responsetype1) {
        postid = postid1;
        user = user1;
        comment = comment1;
        responsedatetime = responsedatetime1;
        responsetype = responsetype1;
    }

    //q3.5
    private String getresponcetype() {
        switch (responsetype) {
            case RESPONNSE_LIKE:
                return "likes";

            case RESPONNSE_COMMENT:

                return "Commentes";
            case RESPONNSE_DISLIKE:
                return "Dislike";

            case RESPONNSE_LOVE:

                return "love";
            default:
                return null;
        }

    }

    //q 3.6
    public int getPostid() {
        return postid;
    }

    //q 3.7
    @Override
    public String toString() {
        String rString = responsedatetime + "\t" + user + " " + getresponcetype();
        if (responsetype == RESPONNSE_COMMENT) {
            return rString + "on this point : " + comment;
        } else {
            return rString + " on this post";
        }
    }

}
