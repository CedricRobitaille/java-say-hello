import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      System.out.println("What is your name?");
      Scanner sc = new Scanner(System.in);
      String name = sc.nextLine().trim();

      System.out.println("Hello, " + name + "!");
      System.out.println("Welcome to Java!");
    }
}

