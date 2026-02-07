import java.util.Scanner;

class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int arr[]=new int[5];

        for(int i =0;i<arr.length;i++){

            arr[i]=sc.nextInt();
        
        }
        arr[2]=5;
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]);
            
        }
        // System.out.print(arr[0]+arr[1]+arr[2]+arr[3]+arr[4]);

        


    }
}