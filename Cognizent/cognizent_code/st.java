import java.util.*;

public class st{

    public static boolean cheakVowel(char c){

        c=Character.toLowerCase(c);
        if(c=='a' || c=='e'|| c=='i' ||c=='o'||c=='u'){
            return true;
        }
        return false;
    }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String s=sc.nextLine();
        String[] arr=s.trim().split(" \\s+");

        String word="00";
        int max=0;
        for(int i=0;i<arr.length;i++){
            int l=arr[i].length();
            if(cheakVowel(arr[i].charAt(0)) && l%2==0){
                if(l>max){
                    max=l;
                    word=arr[i];
                }
            }
        }
        System.out.println(word);

    }
}