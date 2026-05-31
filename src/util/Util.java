package util;

import java.util.Scanner;

public class Util {
    static Scanner scannerStr=new Scanner(System.in);
    static Scanner scannerNum=new Scanner(System.in);



    public  static  int currentId=-1;
    public  static  int userId=10;
    public  static  int postId=50;



    public static String getStr(String text){
        System.out.print(text+": ");
        return scannerStr.nextLine();
    }


    public static int getInt(String text){
        System.out.print(text+": ");
        return scannerNum.nextInt();
    }
}
