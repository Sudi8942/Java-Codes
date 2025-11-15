public class TrappedRainWater {

    public static void main(String[] args) {
        int[] height ={4,2,0,3,2,5};
        System.out.println("Total water trapped="+trap(height));

    }

    public static int trap(int a[])
    {
        int left=0,right=a.length-1;
        int leftmax=0,rightmax=0;
        int water=0;
         while(left<=right)
         {
            leftmax=Math.max(leftmax,a[left]);
            rightmax=Math.max(rightmax,a[right]);

            if(leftmax<rightmax)
            {
                water+=leftmax-a[left];
                left++;
            }

            else
            {
                water+=rightmax-a[right];
                right--;

            }
         }
        return water;
    }
    
}
