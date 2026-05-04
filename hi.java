import java.util.ArrayList;
import java.util.Scanner;
class hi{
    public static void main(String[] args) {
      ArrayList<Integer> arr1=new ArrayList<>();
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size");
        int size=sc.nextInt();
        System.out.println("ENter the value ");
        int x=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("ENter the elemnts");
        int ceilingNO=Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
            if(arr[i]>=x){
               arr1.add(arr[i]);
            }
        }
int smallest=Integer.MAX_VALUE;
        for(int i=0;i<arr1.size();i++){
        if(arr1.get(i) <= smallest){
          smallest=arr1.get(i);
        }




        }
        System.out.println(smallest);
     
      }
        

    }
