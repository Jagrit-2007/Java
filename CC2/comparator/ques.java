package CC2.comparator;
import java.util.Arrays;
import java.util.Comparator;

class College {
    String name;
    int roll;
    int marks;

    College(String name, int roll, int marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    public String toString() {
        return name + " " + roll + " " + marks;
    }
}

class ques {
    public static void main(String[] args) {

        College[] arr = {
            new College("winter", 3, 80),
            new College("Roy", 1, 90),
            new College("Ayden", 5, 89),
            new College("amy", 2, 95),
            new College("calix", 4, 99)
        };

        // Rule 1: Sort by roll number
        Comparator<College> c1 = Comparator.comparingInt(s -> s.roll);

        Arrays.sort(arr, c1);

        System.out.println("Sorted by Roll:");
        System.out.println(Arrays.toString(arr));

        // Rule 2: Sort by marks
        Comparator<College> c2 = Comparator.comparingInt(s -> s.marks);

        Arrays.sort(arr, c2);

        System.out.println("Sorted by Marks:");
        System.out.println(Arrays.toString(arr));
    }
}