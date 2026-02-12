import java.util.*;
class Two_Sum
{
    public static void main(String args[])
    {
        int n,arr[],i,j,fsum,complement;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        n=sc.nextInt();
        for(i=0;i<n;i++)
        {
            System.out.println("Enter the elements of the array");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the sum");
        fsum=sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        set.add(arr[0]);
        for(j=0;j<n;j++)
        {
            complement=fsum-arr[j];
            if
        }
    }
}