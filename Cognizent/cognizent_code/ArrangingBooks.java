public class ArrangingBooks{

    public static int noOfShelf(int k,int[] arr){
        int n=arr.length;
        int sum=0;

        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }
        int count=0;
        while(sum>=k){
            sum=sum-k;
            count++;
        }
        return count;
    }

    public static void main(String[] args){
        int n=sc.nextInt();
        int k=sc.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    }
}