package entity;

public class Comment {
    private  int userId;
    private int PostId;
    private  String comment;

    public Comment(int userId, int postId, String comment) {
        this.userId = userId;
        PostId = postId;
        this.comment = comment;
    }

    public int getUserId() {
        return userId;
    }



    public int getPostId() {
        return PostId;
    }


    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "Comment{" +
                ", comment='" + comment + '\'' +
                '}';
    }
}
