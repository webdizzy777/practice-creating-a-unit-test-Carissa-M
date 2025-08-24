public class Main {

    public static void main(String[] args) {
        //Choose one method you’ve written in the past and write a corresponding JUnit test.
        //Make sure to:
        //  ● Use the @Test annotation
        //  ● Give your test method a descriptive name
        //  ● Include assertions to check for expected behavior
        //  ● Add at least one “happy path” test and one “edge case” if possible
    }

    public static int calculateTotal(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total = Math.addExact(total, number);
        }
        return total;
    }

}
