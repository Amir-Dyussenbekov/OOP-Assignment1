/**
 * One locker of the gym. It can hold the bag of at most one student.
 */
public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) throw new IllegalArgumentException("a locker number must be 1 or more");
        if (size < 1 || size > 100) throw new IllegalArgumentException("a locker size must be 1-100");
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (!isFree()) throw new IllegalStateException("locker " + number + " is taken");
        if (student.getBagSize() > size) throw new IllegalArgumentException("the bag does not fit");
        owner = student;
    }

    public Student take() {
        if (isFree()) throw new IllegalStateException("locker " + number + " is free");
        Student student = owner;
        owner = null;
        return student;
    }

    public int getEmptySpace() {
        return isFree() ? size : size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        String text = "Locker " + number + " (" + size + " l): ";
        return isFree() ? text + "free" : text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}
