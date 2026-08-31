class Main{
    public static void main(String[] args) {
        int[] arr = {-1,2,3,3,4,5,-1};
        int k=4; // max 
        int max = 0;

        int left=0;
        int right = 0;
        int Window_sum = 0;
        while(right<arr.length){
            Window_sum+=arr[right];
              
            if(right - left + 1 == k){
                max=Math.max(max,Window_sum);
                int temp1=left;
                int temp2=right;
                for(int i=temp1;i<=temp2;i++){
                    System.out.print(arr[i]);   
                }
                System.out.print(" "+Window_sum);
                System.out.println();

                Window_sum-=arr[left];
                left++;

                
                
            
            }
           right++; 

        }
System.out.println(max);


    }
}