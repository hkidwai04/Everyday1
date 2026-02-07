public class array3 {
    public static void main(String[] args) {
        int arr[]={1,3,4,5,7,9,11,12,13};
        int key=12;
       
       
        binary_search(arr,key);
    }
    public static void binary_search(int arr[],int key){
        
        int start=0;
        int end =arr.length-1;
        
        while(start<=end){
            
            int mid=(start+end)/2;

            if(key==arr[mid]){
                System.out.println(mid);
                return;
            }
            else if(key<arr[mid]){
                end=mid-1;

            }
            else if(key>arr[mid]){
                start=mid+1;
            }
            
        }
        System.out.println("element not found");

    }
}
