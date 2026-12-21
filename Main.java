import java.util.Scanner;

public class Main {

    public static LockerRoom createRoom() {
        LockerRoom room = new LockerRoom(6);

        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        return room;
    }

    public static void put(LockerRoom room, String name, int size) {
        try {
            Student student = new Student(name, size);
            room.put(student);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Task 1
        System.out.println("Task 1");

        LockerRoom room1 = createRoom();
        room1.status();
        room1.addLocker(0);

        // Task 2
        System.out.println("\nTask 2");

        LockerRoom room2 = createRoom();

        put(room2, "Aliya", 15);
        put(room2, "Dias", 25);
        put(room2, "Timur", 90);
        put(room2, "Aliya", 5);
        put(room2, "Erlan", 120);

        room2.take("Aliya");
        room2.take("Bob");
        room2.status();

        // Task 3
        System.out.println("\nTask 3");

        LockerRoom room3 = createRoom();

        put(room3, "Aliya", 15);
        put(room3, "Dias", 25);
        put(room3, "Erlan", 18);

        room3.where("Dias");
        room3.where("Bob");
        room3.report();

        // Task 4
        System.out.println("\nTask 4");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your barcode: ");
        String barcode = scanner.nextLine();

        while (!barcode.matches("[0-9]{6}")) {
            System.out.println("Error: enter 6 digits");
            barcode = scanner.nextLine();
        }

        LockerRoom room4 = createRoom();

        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            int size = (digit + 1) * 5;

            put(room4, "S" + (i + 1), size);
        }

        room4.take("S2");
        room4.take("S5");

        put(room4, "S7", 40);
        put(room4, "S8", 15);

        room4.report();

        // Task 5
        System.out.println("\nTask 5");

        LockerRoom room5 = createRoom();

        put(room5, "Aliya", 15);
        put(room5, "Dias", 20);
        put(room5, "Timur", 10);
        put(room5, "Aliya", 5);
        put(room5, "Erlan", 120);
        put(room5, "Sam", 90);

        room5.take("Aliya");
        room5.take("Bob");
    }
}