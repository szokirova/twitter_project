package controlller;

import dto.UserDto;
import entity.Comment;
import entity.Post;
import enums.UserRole;
import service.TwitterService;
import util.Util;

import java.util.List;
import java.util.Objects;

import static util.Util.postId;

public class TwitterController {


  private  final  TwitterService service=new TwitterService();



    public  void  start() {
        while (true) {
            System.out.println("""
                    1.Login
                    2.Registration
                    0.Log
                    """);
            int menu = Util.getInt("Choose one");
            switch (menu) {
                case 1 -> Login();
                case 2 -> Registration();
                case 0 -> {
                    return;
                }
            }
        }
    }

    public void Login() {
        String userrname=Util.getStr("Enter username");
        String password=Util.getStr("Enter password");
        UserRole role=service.login(userrname,password);
        if (role==null){
            System.out.println("wrong");
        }
        else if (role.equals(UserRole.USER)){
            UserMenu();
        }
        else  if (role.equals(UserRole.ADMIN)){
           // AdminMenu
        }
    }

    public void Registration () {
            String name = Util.getStr("Enter  your fullname: ");
            String username = Util.getStr("Create username");
            String password = Util.getStr("Create password");
            UserDto dto=new UserDto(name,username,password);
            boolean res=service.registration(dto);
            if (res) System.out.println("Successfully registered");
            else System.out.println("User error");
        }
      //  ---------------------------------------------------User Menu------------------------------------------------------

    private void UserMenu() {
        while (true){
            System.out.println("""
                    1.Add post
                    2.Show my posts
                    3.Show global  posts
                    4.Delete post
                    5.Update post
                    0.Log out""");
            int menu=Util.getInt("Choose one");
            switch (menu){
                case 1->addPost();
                case 2->showMyPosts();
                case 3->showMyGlobalPosts();
                case 4->DaletePost();
                case 5->UpdatePost();
                case 0->{return;}
            }

        }
    }

    private void UpdatePost() {
        List<Post> list = service.getAllPosts();
        System.out.println("---------Posts-------");
        for (Post post : list) {
            System.out.println(post);
        }
        System.out.println("---------------------");

        int postId = Util.getInt("Choose one by id ");
        String text=Util.getStr("Enter Coment: ");
        List<Post> post=service.updatePost(postId,text);
    }

    private void DaletePost() {
        List<Post> list = service.getAllPosts();
        System.out.println("---------Posts-------");
        for (Post post : list) {
            System.out.println(post);
        }
        System.out.println("---------------------");

        int postId = Util.getInt("Choose one by id ");
        List < Post> post = service.daletePost(postId);
    }

    private void showMyGlobalPosts() {
        List<Post> list = service.getAllPosts();
        System.out.println("---------Posts-------");
        for (Post post : list) {
            System.out.println(post);
        }
        System.out.println("---------------------");

        int postId = Util.getInt("Choose one by id ");
        Post post = service.getPostById(postId);

        int likeCount=service.getLikeCount(postId);
        int comentcount=service.getComentCount(postId);
        System.out.println("-------------" + service.getUserById(post.getUserId()).getUsername() + "-------------");
        System.out.println("Title: " + post.getTitle());
        System.out.println(post.getContent());
        System.out.println("Views: " + " Likes:"+likeCount + "  Coments: "+comentcount);

        System.out.println(" 1.Like \n2.Comment");
        int menu = Util.getInt("Choose one");
        if (menu == 1) {
            service.createLike(Util.currentId, postId);
        } else if (menu == 2) {
            List<Comment> comment=service.getAllComents();
            System.out.println("-------------Coments---------");
            if (Objects.isNull(comment)) {
                System.out.println("There are no comments yet");
            }
            for (Comment comment1 : comment) {
                System.out.println(comment1);
            }
            System.out.println("-----------------------------");
            String text=Util.getStr("Coment: ");
            service.createComent(Util.currentId,postId,text);
        }
    }


    private void showMyPosts() {

        List<Post> list=service.getShowMyPost(Util.currentId);
        if (!Objects.isNull(list)) System.out.println("Your posts are unavailable!!!");
        for (Post post : list) {
            System.out.println(post);
        }
    }

    private void addPost() {
        String title=Util.getStr("Enter Title");
        String content=Util.getStr("Enter content");
        boolean res=service.createPost(title,content);
        if (res){
            System.out.println("ok");
        }
        else {
            System.out.println("no");
        }
    }
}
