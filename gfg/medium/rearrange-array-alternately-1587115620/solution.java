class Solution {
    public void rearrange(int arr[]) {
        // code here
        Arrays.sort(arr);
        int left=0;
        int right=arr.length-1;
        int temp[]=new int[arr.length];
        int k=0;
        while(left<=right){
            temp[k]=arr[right];
            k++;
            right--;
            if(left<=right){
                temp[k]=arr[left];
                k++;
                left++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }

    }
}
