public class part49 {

    public static void main(String[] args) {
        int max=Integer.MIN_VALUE;
        int a[]={1,-2,6,-1,3};
        for(int i=0;i<a.length;i++)
        {int s=i;
            for(int j=i;j<a.length;j++){
                int e=j;
                int sum=0;
                for(int k=s;k<=j;k++){
    
            sum=sum+a[k];

                }
                if(max<sum){
                 max=sum;
                }
            }
        }
        System.out.println(max);
    }
}