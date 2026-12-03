public class Smallest {
    public static void main(String[] args) {
        int a = 25;
        int b = 10;
        int c = 15;

        int smallest = a;

        if (b < smallest) {
            smallest = b;
        }

        if (c < smallest) {
            smallest = c;
        }

        System.out.println("Smallest = " + smallest);
    }
}