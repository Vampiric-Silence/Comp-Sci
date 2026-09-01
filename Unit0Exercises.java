public class Unit0Exercises {
    public static void main(String[] args) {
        System.out.println("--- Variable Snapshot ---");
        int score = 85;
        double price = 19.99;
        boolean isPassing = true;
        System.out.print("Score: ");
        System.out.println(score);
        System.out.print("Price: ");
        System.out.println(price);
        System.out.print("Passing: ");
        System.out.println(isPassing);
        System.out.println("--- After Updates ---");
        score = 90;
        price = 22.49;
        isPassing = false;
        System.out.print("Score: ");
        System.out.println(score);
        System.out.print("Price: ");
        System.out.println(price);
        System.out.print("Passing: ");
        System.out.println(isPassing);
    }
}
