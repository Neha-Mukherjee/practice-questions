public class LongestProductivityStreak {
    public static int streak(int[] arr) {
        if(arr.length==0)
            return 0;
        int count = 1;
        int maxCount=1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1])
                count++;
            else
                count = 1;

            if (count > maxCount)
                maxCount = count;
        }
return maxCount;
    }

    public static void main(String[] args) {
        int [] arr = {1,5,7,8,5,1,5,7};
        System.out.println(streak(arr));
    }
}

//time complexity - O(n)
//space complexity - O(1)
//We can solve this problem in a single pass because
// we maintain the current streak length and save the maximum streak length encountered so far.
// Each element only needs to be compared with its previous element