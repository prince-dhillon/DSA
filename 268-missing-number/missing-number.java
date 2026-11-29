class Solution {
    public void swap(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public int missingNumber(int[] arr) {
        int i=0;
        while(i<arr.length){
            if(arr[i]!=i && arr[i]!=arr.length){
                swap(arr,arr[i],i);
            }
            else{
                i++;
            }
        }
        for(i=0; i<arr.length; i++){
            if(arr[i]!=i) return i;
        }
        return arr.length;
    }
}