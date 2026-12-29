import java.util.Arrays;

public class TwoDarray {
    public static void main(String[] args) {
        // Utility methods in Array class
        // 1D array
        int[] arr = new int[3];
        System.out.println("Length: " + arr.length); // 3
        System.out.println(arr[0]); // 0

        // Initialize the values in the arr contigious blocks.
        arr[0] = 300;
        arr[1] = 200;
        arr[2] = 100;
        // arr[3] = 400; // JVM bhai throws runtime error as array size is 3

        // Retriveing elements from array object.
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);

        // Sort method
        int[] arr2 = { 4, 5, 1 };
        Arrays.sort(arr2);

        int[] newArray = Arrays.copyOf(arr, 2);
        System.out.println(newArray[0]);
        System.out.println(newArray[1]);
        // System.out.println(newArray[2]);
        // System.out.println(newArray[2]);
        // System.out.println(newArray[3]); // 0
        // System.out.println(newArray[4]); // 0

        int[] b = new int[3];
        b[0] = 100;
        b[1] = 500;
        b[2] = 400;

        boolean res = Arrays.equals(arr, b);
        System.out.println(res); // false

        int ress = Arrays.compare(arr, b);
        System.out.println(ress);

        System.out.println(Arrays.toString(arr)); // It converts the existing array elements into string format in
                                                  // square brackets with comma seperated values.
        // ["300","200","100"]

        System.out.println("Code completed.......");
    }
}