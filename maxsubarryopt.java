public class maxsubarryopt {
    public static void main(String [] args)
    {
        int s,max=Integer.MIN_VALUE;
        int a[]={1,-2,6,-1,3};
        int p[]=new int[a.length];
        p[0]=a[0];
        for(int i=1;i<p.length;i++)
        {
            p[i]=p[i-1]+a[i];
        }
        for(int i=0;i<p.length;i++)
        {
            System.out.println(p[i]);
        }
        for(int i=0;i<p.length;i++)
        {
            int st=i;
            s=0;
            for(int j=i;j<p.length;j++)
            {
                int e=j;
                if(st<=0)
                {
                    s=p[e];
                }
                else{
                 s=p[e]-p[st-1];
                }
                if(max<s)
                {
                    max=s;
                }
             }
        }
        System.out.print("max of sub array"+max);
    }
}
