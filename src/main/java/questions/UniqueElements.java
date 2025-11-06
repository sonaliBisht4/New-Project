package questions;

public class UniqueElements {
    public static void main(String[] args) {
        
        int[] num = {1, 1, 3, 1, 2, 4, 5, 2, 4, 5};
        int[] uni = new int[num.length]; // to store unique elements
        int uniqueCount = 0; // number of unique elements found

        // Loop through each number
        for (int i = 0; i < num.length; i++) {
            boolean isDuplicate = false;

            // Check if number already exists in unique[]
            for (int j = 0; j < uniqueCount; j++) {
                if (num[i] == uni[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            // If not duplicate, add it to unique[]
            if (!isDuplicate) {
                uni[uniqueCount] = num[i];
                uniqueCount++;
            }
        }

        // Print input
        System.out.print("Input: {");
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]);
            if (i < num.length - 1) System.out.print(", ");
        }
        System.out.println("}");

        // Print output (unique values)
        System.out.print("Output: {");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(uni[i]);
            if (i < uniqueCount - 1) System.out.print(", ");
        }
        System.out.println("}");
    }
}
