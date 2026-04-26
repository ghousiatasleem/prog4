package org.example;

public class App {
    public static void main(String[] args){
        System.out.println("hello maven");
        System.out.println("This is the simple realworld example...");
        int a =5;
        int b =10;
        System.out.println("sum of "+a+"and"+b+"is"+Sum(a,b));
    }
    public static int Sum(int x, int y){
        return x+y;
    }
}
