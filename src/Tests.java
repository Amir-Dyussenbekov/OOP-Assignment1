/**
 * Simple tests without external libraries.
 * Each test starts with the lockers of Task 1 (10 20 20 30 50 80),
 * runs the commands and checks the output of the last one.
 * Run: java -cp out Tests
 */
public class Tests {
    private static int total = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        test("put Aliya 15", "Aliya -> locker 2 (20 l)");
        test("put Aliya 15; put Dias 18", "Dias -> locker 3 (20 l)");
        test("put Aliya 15; take Aliya", "Aliya took the bag from locker 2");
        test("put Dias 25; where Dias", "Dias: locker 4");
        test("put Aliya 20", "Aliya -> locker 2 (20 l)");
        test("put Max 80", "Max -> locker 6 (80 l)");
        test("put Max 100", "Error: no free locker for Max");
        test("put A 15; put B 25; put C 18; report", "Occupied volume: 70 l (bags 58 l, empty 12 l)");
        test("put Erlan 120", "Error: a bag must have 1-100 l");
        test("put Erlan 0", "Error: a bag must have 1-100 l");
        test("put Erlan abc", "Error: abc is not a number");
        test("put Aliya 15; put Aliya 5", "Error: Aliya already has a locker");
        test("take Bob", "Error: Bob has no locker");
        test("dance", "Error: unknown command");
        testSetup("3", "10 0 30", "Error: a locker size must be 1-100");
        testSetup("3", "10 20", "Error: expected 3 sizes");
        System.out.println("Passed " + passed + " of " + total);
    }

    private static void test(String commands, String expected) {
        LockerRoom room = Main.createRoom("6", "10 20 20 30 50 80");
        String actual = "";
        for (String command : commands.split(";")) {
            actual = Main.runCommand(room, command);
        }
        String[] lines = actual.split("\n");
        check(commands, expected, lines[lines.length - 1]);
    }

    private static void testSetup(String count, String sizes, String expected) {
        String actual;
        try {
            actual = Main.createRoom(count, sizes).getStatus();
        } catch (RuntimeException e) {
            actual = "Error: " + e.getMessage();
        }
        check(count + " / " + sizes, expected, actual);
    }

    private static void check(String input, String expected, String actual) {
        total++;
        boolean ok = actual.equals(expected);
        if (ok) passed++;
        System.out.printf("%-3d| %-37s| %-46s| %-46s| %s%n", total, input, expected, actual, ok ? "PASS" : "FAIL");
    }
}
