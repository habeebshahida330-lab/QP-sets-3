public class SecondMax {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 35};

        int largest = 0;
        int second = 0;
        boolean hasLargest = false;
        boolean hasSecond = false;

        for (int num : arr) {
            if (!hasLargest || num > largest) {
                if (hasLargest) {
                    second = largest;
                    hasSecond = true;
                }

                largest = num;
                hasLargest = true;
            } else if (num < largest &&
                       (!hasSecond || num > second)) {
                second = num;
                hasSecond = true;
            }
        }

        if (hasSecond) {
            System.out.println("Second largest = " + second);
        } else {
            System.out.println("No second-largest distinct element");
        }
    }
}