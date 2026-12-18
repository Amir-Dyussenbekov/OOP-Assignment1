/**
 * All lockers of the gym. Gives lockers to students by the rules:
 * the smallest free locker that fits the bag (smaller number on a tie),
 * and only one locker per student.
 */
public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("the number of lockers must be 1 or more");
        lockers = new Locker[capacity];
    }

    public void addLocker(int size) {
        if (count == lockers.length) throw new IllegalStateException("there is no place for more lockers");
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (find(student.getName()) != null) throw new IllegalStateException(student.getName() + " already has a locker");
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && student.getBagSize() <= locker.getSize()
                    && (best == null || locker.getSize() < best.getSize())) {
                best = locker;
            }
        }
        if (best == null) throw new IllegalStateException("no free locker for " + student.getName());
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = getLockerOf(name);
        locker.take();
        return locker;
    }

    public Locker getLockerOf(String name) {
        Locker locker = find(name);
        if (locker == null) throw new IllegalArgumentException(name + " has no locker");
        return locker;
    }

    private Locker find(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) return lockers[i];
        }
        return null;
    }

    public String getStatus() {
        String text = "";
        for (int i = 0; i < count; i++) {
            text += lockers[i] + "\n";
        }
        return text.trim();
    }

    public String getReport() {
        String text = "";
        int occupied = 0, freeVolume = 0, occupiedVolume = 0, bagsVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text += locker;
            if (locker.isFree()) {
                freeVolume += locker.getSize();
            } else {
                text += ", empty " + locker.getEmptySpace() + " l";
                occupied++;
                occupiedVolume += locker.getSize();
                bagsVolume += locker.getOwner().getBagSize();
            }
            text += "\n";
        }
        return text + "Occupied lockers: " + occupied + " of " + count + "\n"
                + "Free volume: " + freeVolume + " l\n"
                + "Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty "
                + (occupiedVolume - bagsVolume) + " l)";
    }
}
