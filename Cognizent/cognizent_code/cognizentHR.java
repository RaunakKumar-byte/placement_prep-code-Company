import java.util.*;

public class hopValue{

    public static List<Integer> sameEmp(int[] arr1, int[] arr2){
        int n1=arr.length;
        int n2=arr.length;
        HashMap<Integer> map=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();

        for(int i=0;i<n1;i++){
            map.put(arr[i]);
        }

        for(int i=0;i<n2;i++){
            if(map.containsKey(arr2[i])){
                list.add(arr2[i]);
            }
        }
      return list;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    

    }
}