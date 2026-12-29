public class Strings {
    // Task: Practice the variable arguments
    // static void addNums(int a, int b) {
    //     System.out.println("Addition of two nums: " + (a + b));
    // }

    // static void addNums(int a, int b, int c) {
    //     System.out.println("Addition of two nums: " + (a + b + c));
    // }

    static void addNums(int b, int ...arr) { // int[] arr
        int res = 0;
        for(int vals: arr) {
            // res = res + vals;
            res += vals; // Short Hand syntax.
            // 1st iteration --> 0 + 1 = 1
            // res = 1
            // 2st iteration --> 1 + 2 = 3
            // res = 3
            // 3st iteration --> 3 + 3 = 6
            // res = 6
        }
        System.out.println(res); // 6
    }

    public static void main(String[] args) {
        // Strings.addNums(2, 2);
        // Strings.addNums(2, 2,3);
        // Strings.addNums(); // In this case, array will be empty.
        Strings.addNums(10);
    }
}