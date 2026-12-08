public class multiplyarrayexpect {
     public static void proct(int a[]) {
         int prefix[]=new int[a.length];
         int sufix[]=new int[a.length];
         int ans[]=new int[a.length];
         prefix[0]=1;
         sufix[a.length-1]=1;
         for (int i = 1; i < a.length; i++) {
             prefix[i]=prefix[i-1]*a[i-1];}
         for (int i = a.length-2; i>=0; i--) {
             sufix[i]=sufix[i+1]*a[i+1];}
        for (int i = 0; i < a.length; i++) {
            ans[i]=prefix[i]*sufix[i];
            
        }
          for (int i = 0; i < a.length; i++) {
             System.out.println(ans[i]);
            }   
         
     }
    public static void main(String[] args) {
        int a[]={1,2,3,4};
        proct(a);
    }
}
