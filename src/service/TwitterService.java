package service;

import dto.UserDto;
import entity.Comment;
import entity.Like;
import entity.Post;
import entity.User;
import enums.UserRole;
import enums.UserStatus;
import repository.TwitterRepository;
import util.Util;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class TwitterService {
    private TwitterRepository repository=new TwitterRepository();

    public  boolean registration(UserDto dto){
        User test=repository.getUserByUsername(dto.username());
        if (test!=null)return  false;
        User user=new User(Util.userId++, dto.username(), dto.fullname(), dto.password(), UserRole.USER, UserStatus.Aktive);
        repository.saveUser(user);
        return  true;
    }

    public UserRole login(String userrname, String password) {
        User user = repository.getUserByUsername(userrname);
        if (user==null)return  null;
        else  if(!user.getPassword().equals(password)) return null;
        Util.currentId= user.getId();
        return user.getUserRole();
    }

    public boolean createPost(String title, String content) {
        User user=repository.getUserById(Util.currentId);
        if (user.getUserStatus().equals(UserStatus.Block))return  false;
        Post post=new Post(Util.postId++,title,content,Util.currentId);
        repository.savePost(post);
        return  true;

    }

    public List<Post> getAllPosts() {
        return  repository.getAllPosts();
    }
    public  Post getPostById(int id){
        return  repository.getPostById(id);
    }
    public  User getUserById(int id){
        return  repository.getUserById(id);
   }

    public void createLike(int currentId, int postId) {
        Like like=new Like(currentId,postId);
        repository.savelike(like);
    }

    public int getLikeCount(int postId) {
        int count=0;
        List<Like> list=repository.getAllLikes();
        for (Like like : list) {
            if (like.getPostId()==postId) count++;

        }

        return count;


    }

    public List<Post> getShowMyPost(int currentId) {
      List<Post> posts =repository.getAllPosts();
      List<Post> posts1=new LinkedList<>();
        for (Post post : posts) {
            if (Objects.nonNull(post)&&post.getUserId()==currentId){
                posts1.add(post);
            }
        }
        return posts1;
        }

    public void createComent(int currentId, int postId, String text) {
        Comment comment=new Comment(currentId,postId,text);
        repository.saveComent(comment);
    }

    public List<Comment> getAllComents() {
        return repository.getAllComents();
    }

    public int getComentCount(int postId) {
        int count=0;
        List<Comment> comments=repository.getAllComents();
        for (Comment comment : comments) {
            if (comment.getPostId()==postId) count++;

        }

        return count;
    }

    public List<Post> daletePost(int postId) {
        List<Post> posts=repository.getAllPosts();
        for (Post post : posts) {
            if (!Objects.isNull(post)&&post.getId()==postId){
                posts.remove(post);
            }
        }
        return posts;
    }

    public List<Post> updatePost(int postId,String text) {
        List<Post> posts=repository.getAllPosts();
        for (Post post : posts) {
            if (!Objects.isNull(post)&&post.getId()==postId){
             posts.set(postId,text);
            }
        }
        return posts;
    }
}
