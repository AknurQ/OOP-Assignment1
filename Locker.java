public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: invalid locker number");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }

        this.number = number;
        this.size = size;
        this.owner = null;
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
    public boolean isFree() {
        return owner == null;
    }
    public void put(Student student) {
        if (student == null) {
            System.out.println("Error: invalid student");
        } else if (!isFree()) {
            System.out.println("Error: locker is occupied");
        } else if (student.getBagSize() > size) {
            System.out.println("Error: bag is too big");
        } else {
            owner = student;
        }
    }
    public void take() {
        owner = null;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }
}