import java.util.*;

public class descriptyingString{


        public static boolean isCharacter(char c){
            return Character.isLetter(c);
        }

        public static boolean isDigit(char c){
            return Character.isDigit(c);
        }


//     public static boolean isCharacter(char c) {
//     return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
// }

// public static boolean isDigit(char c) {
//     return c >= '0' && c <= '9';
// }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String s=sc.nextLine();

        String r="";
        boolean expectAlphaNumber=true;
        for(int i=0;i<s.length()-1;i++){
            char a=s.charAt(i);
            char b=s.charAt(i+1);

            if(expectAlphaNumber && isCharacter(a) && isDigit(b)){
                r+=a;
                r+=b;
                expectAlphaNumber=false;
                i++;
            }else if(!expectAlphaNumber && isDigit(a) && isCharacter(b)){
                r+=a;
                r+=b;
                expectAlphaNumber=true;
                i++;
            }
        }
        System.out.println(r);
    }
}