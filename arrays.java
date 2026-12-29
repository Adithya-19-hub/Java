public class arrays {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };

        // for-loop.
        // for(int ini = 0;ini < arr.length;ini++) {
        // System.out.println(arr[ini]);
        // }

        // Initialization
        // int b = 0;
        // while(b < arr.length) {
        // System.out.println(arr[b]);
        // // updation
        // b++; // alway's increment's by 1 in bydefault.
        // }

        // int elements = 0; // Initialization
        // do{
        // System.out.println(arr[elements]);
        // elements++;
        // } while(elements < arr.length);

        // Iterate an array using the for-each loop
        for (int elements : arr) {
            System.out.println(elements);
        }
    }
}

/*
 * 1st iteration --
 * initially k sets to 0 (k = 0)
 * j = 0
 * k = 0
 * j = 0
 * j = 1
 * k = 0
 * j = 1
 * j = 2
 * k = 0
 * j = 2
 * 
 * 2st iteration --
 * k sets to 1 (k = 1)
 * 
 * j = 0
 * k = 1
 * j = 0
 * j = 1
 * k = 1
 * j = 1
 * j = 2
 * k = 1
 * j = 2
 * 
 * 3st iteration --
 * k sets to 2 (k = 2)
 * 
 * j = 0
 * k = 2
 * j = 0
 * j = 1
 * k = 2
 * j = 1
 * j = 2
 * k = 2
 * j = 2
 * 
 * o/p: 000102101112202122
 */
