class Solution {
    public int peakIndexInMountainArray(int[] arr) {
       //binary search
    int n  = arr.length;
    int  lo = 1 , hi = n-2;

    while(lo <= hi) {
        int mid = (lo+hi)/2;
        if(arr[mid]>arr[mid-1] && arr[mid] > arr[mid+1])
        return mid;
        else if(arr[mid] > arr[mid-1] && arr[mid] < arr[mid+1])
        lo = mid + 1;
        else if (arr[mid] < arr[mid-1] && arr[mid]>arr[mid+1])
        hi=mid-1;
    } 
        return 95995;
    }
}
// linear search // t.c o(n) 
// int max = arr[0];
        // int indx = 0;
        // for (int i = 0; i < arr.length; i++) {
        //     if (max < arr[i]) {
        //         max = arr[i];
        //         indx = i;
        //     }
        // }