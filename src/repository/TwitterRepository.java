package repository;

import entity.Comment;
import entity.Like;
import entity.Post;
import entity.User;

import java.util.*;

public class TwitterRepository {
    private List<User> userList=new ArrayList<>();
    private LinkedList<Post> postlist=new LinkedList<>();

    private  LinkedList<Like> likelist=new LinkedList<>();
    private  LinkedList<Comment> comments=new LinkedList<>();

    public void saveUser(User user){
        userList.add(user);
    }
    public void savePost(Post post){
        postlist.add(post);
    }

    public  User getUserByUsername(String username){
        for (User user : userList) {
            if ( Objects.nonNull(user)&&user.getUsername().equals(username)) {
            return user;
            }
        }
        return  null;
    }
    public  User getUserById(int id){
        for (User user : userList) {
          if (Objects.nonNull(user)&& user.getId()==id){
              return  user;
          }
        }
        return  null;
    }

    public List<Post> getAllPosts() {
        return  postlist;
    }

    public Post getPostById(int id) {
        for (Post post : postlist) {
            if (post.getId()==id){
                return  post;
            }
        }
        return  null;
    }

    public void savelike(Like like) {
        likelist.add(like);
    }
    public  List<Like> getAllLikes(){
        return  likelist;
    }

    public void saveComent(Comment comment) {
      comments.add(comment);
    }

    public List<Comment> getAllComents() {
        return comments;
    }

}
