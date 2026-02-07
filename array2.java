public class array2 {
    public static void main(String[] args) {
        int arr[]={1,3,4,6,7,9,0,57,2};
        int largest=0;
               
        for(int i=0;i<arr.length;i++)
        {
          if(arr[i]>largest){
            largest=arr[i];

          }
        }
        System.out.println(largest);

    }
}
