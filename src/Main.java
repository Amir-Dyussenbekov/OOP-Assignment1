import java.util.Scanner;

/**
 * Console program. Main only reads the data, creates objects,
 * calls their methods and prints the results; all rules are in the classes.
 *
 * Input:
 *   line 1: number of lockers, e.g. 6
 *   line 2: their sizes,       e.g. 10 20 20 30 50 80
 *   then commands: put NAME SIZE | take NAME | where NAME | status | report
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;
        while (room == null && scanner.hasNextLine()) {
            String countLine = scanner.nextLine();
            String sizesLine = scanner.hasNextLine() ? scanner.nextLine() : "";
            try {
                room = createRoom(countLine, sizesLine);
                System.out.println(room.getStatus());
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        while (room != null && scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (!line.isBlank()) System.out.println(runCommand(room, line));
        }
    }

    public static LockerRoom createRoom(String countLine, String sizesLine) {
        int count = parseNumber(countLine);
        String[] sizes = sizesLine.trim().split("\\s+");
        LockerRoom room = new LockerRoom(count);
        if (sizes.length != count) throw new IllegalArgumentException("expected " + count + " sizes");
        for (String size : sizes) {
            room.addLocker(parseNumber(size));
        }
        return room;
    }

    public static String runCommand(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        try {
            if (words[0].equals("put") && words.length == 3) {
                Locker locker = room.put(new Student(words[1], parseNumber(words[2])));
                return words[1] + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
            }
            if (words[0].equals("take") && words.length == 2) {
                return words[1] + " took the bag from locker " + room.take(words[1]).getNumber();
            }
            if (words[0].equals("where") && words.length == 2) {
                return words[1] + ": locker " + room.getLockerOf(words[1]).getNumber();
            }
            if (words[0].equals("status")) return room.getStatus();
            if (words[0].equals("report")) return room.getReport();
            return "Error: unknown command";
        } catch (RuntimeException e) {
            return "Error: " + e.getMessage();
        }
    }

    private static int parseNumber(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(text.trim() + " is not a number");
        }
    }
}
