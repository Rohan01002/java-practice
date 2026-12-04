public class maxsubkandelsalgo {
    public static void main(String [] args)
    {
        int s=0,max=Integer.MIN_VALUE;
        int a[]={1,-2,6,-1,3};
        for(int i=0;i<a.length;i++)
        {
            s=s+a[i];
            if(s<0)
            {
                s=0;
            }
            max=Math.max(max,s);
        }
        System.out.print("max of sub array"+max);
    }
}
