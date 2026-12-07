public class twodarray1 {
    public static void main(String[] args) {
        int a[][]={{4,7,8},{8,8,7}},count=0;
        for(int i=0;i<a.length;i++)
        {
            for(int j=0;j<a[i].length;j++)
            {  if(a[i][j]==7){
                count++;
            }
              
        }
    }
        System.out.println("count of 7 is "+count);
    
}
}