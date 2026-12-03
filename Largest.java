public class Largest {
    public static void main(String[] args) {
        int a = 25;
        int b = 40;
        int c = 15;

        int largest = a;

        if (b > largest) {
            largest = b;
        }

        if (c > largest) {
            largest = c;
        }

        System.out.println("Largest = " + largest);
    }
}