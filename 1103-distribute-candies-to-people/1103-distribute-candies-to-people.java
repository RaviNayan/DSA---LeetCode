class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int n = candies;
        int count = 1;
        int ind = 0;
        int[] arr = new int[num_people];
        Arrays.fill(arr, 0);
        while(n-count>=0){
            if (ind==num_people){
                ind = 0;
            }
            arr[ind++] += count;
            n-=count++;
        }
        if (ind==num_people){
            arr[0]+=n;
        }
        else{
            arr[ind] += n;
        }
        return arr;
    }
}