import java.util.*;
class Two_Sum
{
    public static void main(String[] args)
    {
        int n,arr[],i,j,fsum,complement,index1=-1,index2=-1;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        n=sc.nextInt();
        arr=new int[n];
        for(i=0;i<n;i++)
        {
            System.out.println("Enter the elements of the array");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the sum");
        fsum=sc.nextInt();
        HashMap<Integer,Integer> set = new HashMap<>();
        for(j=0;j<n;j++)
        {
            complement=fsum-arr[j];
            
            if(set.containsKey(complement))
            {
                index1=j;
                index2=set.get(complement);
                break;
            }
            set.put(arr[j],j);

        }
        if(index1==-1 && index2==-1)
        System.out.println("the twoSum doesnt exist");
        else 
        System.out.println("TwoSum exists at"+index1+" and "+index2);
    
    }
}