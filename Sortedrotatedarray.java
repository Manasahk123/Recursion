import java.util.*;

public class Sortedrotatedarray{

    public static int  search(int arr[],int target,int si,int ei){
        int mid=si+(ei-si)/2;

        if(arr[mid]==target){
            return mid;
        }

       if(arr[si]<=arr[mid]){
        if(arr[si]<=target&&target<=arr[mid]){
            return search(arr,target,si,mid);
        }else{
            return search(arr,target,mid+1,ei);
        }
    }
        else{
            if(arr[mid]<=target&&target<=arr[ei]){
                return search(arr,target,mid+1,ei);
            }else{
                return search(arr,target,si,mid-1);
            }
        
       }
    }
    public static void main(String[] args) {
        int arr[]={8,9,3,4,5,7};
        int target=9;


       int targetIdx= search(arr,target,0,arr.length-1);
       System.out.println("key is found at index:"+targetIdx);
    }
}

    


