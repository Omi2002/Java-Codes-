package Array;

import java.util.Scanner;

public class Create_Array {
    public static void main(String[] args) {
        int arr[] = new int[5];
        int arr2[] = {1,3,4,5,6};
        System.out.println(arr2[4]);
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the array elements : ");
            for(int i=0;i<5;i++){
                arr[i] = sc.nextInt();
            }
        }
        System.out.println("Print the length of array:"+arr.length);
        for( int i=0;i<5;i++){
            System.out.print(+arr[i] +" ");
        }
        Create_Array c1 = new Create_Array();
        c1.findLargestAndSmallest(arr);
        int sum = c1.sumOfArray(arr2);
        System.out.println("Sum of element is :"+sum);
    }

    // Find largest and smallest element in array
    public void findLargestAndSmallest(int arr[]){
        int max = arr[0];
        int min = arr[0];
        for(int i=1;i<arr.length;i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        for(int i=1;i<arr.length;i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println("Largest element is :"+max+"smallest element is :"+min);
    }

     // Sum of all array's 
    public int sumOfArray(int arr[]){
        int sum = 0;
        for(int i=1;i<arr.length;i++){
            sum = arr[i]+sum;
        }
        return sum;
    }
}
