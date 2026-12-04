class Solution {
    public int[] replaceElements(int[] arr) {
        int w = 0;
        int max = -1;

        for (int i = arr.length-1; i > w; i--) {
            if(arr[i] > max){ //1 > 2 : true 
                max = arr[i]; //max = 2
            }

            if(i == w+1){ //i: 5, w:3 (4)
                arr[w] = max;
                w++;
                i=arr.length;
                max = 0;
            }
        }

        arr[arr.length-1] = -1;
        return arr;
    }
}