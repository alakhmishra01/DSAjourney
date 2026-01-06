import java.util.*;
class arrsort
{

public static void main(String args[])
{
    int a[]=new int[5];
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter array elements");
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
    //Arrays.sort(a);
    //for(int i=0;i<a.length;i++)
   // {
     //   System.out.println(a[i]);
    //}
    
    for(int i=0;i<a.length;i++)
    {
        for(int j=i+1;j<a.length;j++)
    { int k;
        if(a[i]>a[j])
        {
            k=a[i];
            a[i]=a[j];
            a[j]=k;
        }
    
    }}
    for(int k=0;k<a.length;k++)
    {
        System.out.print(a[k]);
    }



}}