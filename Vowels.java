import java.util.Scanner;

public class Vowels {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a String:");
        String str = sc.nextLine().toLowerCase();
        int count =0;
        for (char ch : str.toCharArray()){
            if("aeiou".indexOf(ch)!=-1){
                count++;
            }
        }
        System.out.println("Total number of vowel in given String are: "+count);
    }
}
