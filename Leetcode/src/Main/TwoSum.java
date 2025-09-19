//https://leetcode.com/problems/two-sum/

public static int[] twoSumBasic(int[] nums, int target) {

    int[] twoSumBasic = new int[]{-1, -1};

    for (int i = 0; i < nums.length - 1; i++) {

        for (int j = i + 1; j < nums.length; j++) {
            if (nums[j] + nums[i] == target) {
                //we have a winner!
                System.out.println("let's go walkies: " + "we are here now: " + nums[i] + " we might have a solution:" + nums[j]);
                twoSumBasic[0] = i;
                twoSumBasic[1] = j;
                return twoSumBasic;
            }
        }
    } // we might get here...with no solution. like 5 and 3 but target is 10
    // but you know nobody asked me to implement that so (meh)
    return twoSumBasic;
} //m

static void main() {
    int target = 22;
    int[] nums = new int[]{2, 7, 11, 15}; // well this one has NO SOLUTION MUHAHA
    int[] result = twoSumBasic(nums, target);

    //so this is bad, it is not generic, it does not clarify my results
    //but if we see -1, -1 there was no match so meh for now
    System.out.print("our first match index is: " + result[0] + " Our second match index is: " + result[1]);

    //run the tests...
} //main
//class

//run with some meaningful test cuts and how do we gen test data???

//do some performance timing...must be something smart for that.