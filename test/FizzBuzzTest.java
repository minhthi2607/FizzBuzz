import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

//    @org.junit.jupiter.api.Test
//    void testBuzzWhenDivisibleBy5() {
//        int number = 5;
//        assertEquals("Buzz", FizzBuzz.checkFizzBuzz(number));
//    }

    @org.junit.jupiter.api.Test
    void testContainsDigit3() {
        assertEquals("Fizz", FizzBuzz.checkFizzBuzz(13));
    }

    @org.junit.jupiter.api.Test
    void testContainsDigit5() {
        assertEquals("Buzz", FizzBuzz.checkFizzBuzz(52));
    }

    @org.junit.jupiter.api.Test
    void testContains3And5() {
        assertEquals("FizzBuzz", FizzBuzz.checkFizzBuzz(35));
    }

    @org.junit.jupiter.api.Test
    void testReadNumber() {
        assertEquals("hai sáu", FizzBuzz.checkFizzBuzz(26));
    }


}