public class array4 {

    public static void main(String[] args) {
     int arr[]={0,1,2,3,4,5,6,7,8,9};
     int rev[]=new int[arr.length];
      
    reverse(arr,rev);
    }
    public static void reverse(int arr[],int rev[]){
        int l=arr.length;
        for(int i=0;i<l-1;i++){
        rev[i]=arr[l-i-1];
        
     }

      for(int x=0;x<rev.length;x++){
        System.out.print(rev[x]+" ");
     }
     return;
    }


}
