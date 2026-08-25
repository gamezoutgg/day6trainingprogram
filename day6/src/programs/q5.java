package programs;
 import java.util.Scanner;
public class q5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = input.nextLine();
        StringBuilder text = new StringBuilder(word);
        text.append(" Java");
        System.out.println("After append: " + text);
        text.reverse();
        System.out.println("After reverse: " + text);
        text.delete(0, 5);
        System.out.println("After delete: " + text);
        input.close();
    }
}