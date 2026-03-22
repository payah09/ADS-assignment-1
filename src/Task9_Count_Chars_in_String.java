import java.util.Scanner;

public class Task9_Count_Chars_in_String {
    public static void main(String[] args) {
        System.out.print("Enter a string: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.print("Total characters: " + charCount(str));
    }
    public static int charCount(String str) {
        if (str == ""){
            return 0;
        }
        return 1 + charCount(str.substring(1));
    }
}
