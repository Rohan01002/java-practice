public class I {
    public static void main(String[] args) {
        int a[]={5,4,3,2,1};
        int temp,min_value;
        System.out.println("Before sorting");
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
        for(int i=0;i<a.length;i++)
        {    min_value=i;
            for(int j=i+1;j<a.length;j++)
            {    if(a[min_value]>a[j]){
                min_value=j;
            }
            }
            temp=a[min_value];
            a[min_value]=a[i];
            a[i]=temp;
        }
        System.out.println("After siorting");
        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }
}