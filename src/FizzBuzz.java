public class FizzBuzz {

    public static boolean isDivisibleBy5(int number) {
        return  number % 5 == 0;
    }

    public static boolean isDivisibleBy3(int number) {
        return  number % 3 == 0;
    }

    static boolean containsDigit3(int number) {
        return String.valueOf(number).contains("3");
    }

    static boolean containsDigit5(int number) {
        return String.valueOf(number).contains("5");
    }


    public static String checkFizzBuzz(int number) {
        boolean fizz = isDivisibleBy3(number) || containsDigit3(number);
        boolean buzz = isDivisibleBy5(number) || containsDigit5(number);

        if (fizz && buzz) {
            return "FizzBuzz";
        }
        if (fizz) {
            return "Fizz";
        }
        if (buzz) {
            return "Buzz";
        }

        return readNumber(number);
    }

    static String readNumber(int number) {
        String[] digits = {
                "không", "một", "hai", "ba", "bốn",
                "năm", "sáu", "bảy", "tám", "chín"
        };

        if (number < 10) {
            return digits[number];
        }

        int tens = number / 10;
        int units = number % 10;

        return digits[tens] + " " + digits[units];
    }



}
