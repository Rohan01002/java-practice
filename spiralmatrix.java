public class spiralmatrix {
    public static void main(String[] args) {
        int a[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int startrow=0,startcol=0,endrow=a.length-1,endcol=a[0].length-1;
        while(startrow<=endrow&&startcol<=endcol){
            //top
            for(int i=startrow;i<=endcol;i++)
            {
                System.out.print(a[startrow][i]+" ");
            }
            //right
            for(int i=startrow+1;i<=endrow;i++)
            {
                System.out.print(a[i][endcol]+" ");
            } 
            //bottom
            for(int i=endcol-1;i>=startcol;i--)
            { if(startrow==endrow)
            {
                break;
            }
                System.out.print(a[endrow][i]+" ");
            }
            //left
            for(int i=endrow-1;i>=startrow+1;i--)
            { if(startcol==endcol)
            {
                break;
            }
                System.out.print(a[i][startcol]+" ");
            }
            startcol++;
            startrow++;
            endcol--;
            endrow--;

        }
    }
}
