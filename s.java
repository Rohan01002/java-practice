public class s {
    public static void main(String[]args)
    {
        int a[]={5,4,3,2,1};
        System.out.println("Before sorting");
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
        for(int i=0;i<a.length;i++)
        {
            int j=i;
            while((j>0)&&(a[j-1]>a[j]))
            {
                int temp=a[j-1];
                a[j-1]=a[j];
                a[j]=temp;
                j--;
            }
        }
        System.out.println("After sorting");
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }
}
