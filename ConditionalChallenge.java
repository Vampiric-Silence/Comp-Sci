public class ConditionalChallenge {
    public static void main(String[] args) {
        System.out.println("--- Part 1: Temperature Converter ---");
        double temperature = 75.0;
        boolean isCold = true;
        if (isCold = true){
            temperature = temperature - 15;}
        else {
            temperature = temperature + 10;}
        System.out.print("Temperature: ");
        System.out.println(temperature);
        System.out.println("--- Part 2: Grade Calculator ---");
        int score = 85;
        System.out.print("Score: ");
        System.out.println(score);
        if (score >= 70){
            System.out.println("Passed.");
        }
        else {
            System.out.println("Failed");
        }
        System.out.println("--- Part 3: Season Determiner ---");
        int temp = 65;
        System.out.print("Temperature: ");
        System.out.println(temp);
        if (temp > 80){
            System.out.println("Season: Summer");}
        else if (temp >= 60) {
            System.out.println("Season: Spring");}
        else if (temp >= 40) {
            System.out.println("Season: Fall");}
        else {
            System.out.println("Season: Winter");}
        System.out.println("--- Part 4: Number Classifier ---");
        int number = 42;
        System.out.print("Number: ");
        System.out.println(number);
        System.out.print(number);
        if (number > 0){
            System.out.println(" is Positive");
        }
        else if (number == 0){
            System.out.println(" is Zero");
        }
        else if (number < 0){
            System.out.println(" is Negative");
        }
        System.out.print(number);
        if (number % 2 == 0){
            System.out.println(" is Even");
        }
        else if (number % 2 != 0){
            System.out.println(" is Odd");
        }
        System.out.print(number);
        if (number % 5 == 0){
            System.out.println(" is a multiple of 5");
        }
        else if (number % 5 != 0){
            System.out.println(" is not a multiple of 5");
        }
        System.out.print(number);
        if (number % 3 == 0){
            System.out.println(" is a multiple of 3");
        }
        else if (number % 3 != 0){
            System.out.println(" is not a multiple of 3");
        }
    }
}

