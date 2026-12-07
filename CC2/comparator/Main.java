package CC2.comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// 1. College Class Definition
class College {
    private String name;
    private int nirfRank;
    private int totalStudents;

    public College(String name, int nirfRank, int totalStudents) {
        this.name = name;
        this.nirfRank = nirfRank;
        this.totalStudents = totalStudents;
    }

    public String getName() {
        return name;
    }

    public int getNirfRank() {
        return nirfRank;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    @Override
    public String toString() {
        return String.format("%-20s | Rank: %-3d | Students: %-5d", name, nirfRank, totalStudents);
    }
}

// 2. Rule 1: Comparator to sort by NIRF Rank (Ascending)
class RankComparator implements Comparator<College> {
    @Override
    public int compare(College c1, College c2) {
        return Integer.compare(c1.getNirfRank(), c2.getNirfRank());
    }
}

// 3. Rule 2: Comparator to sort by Student Count (Descending)
class StudentCountComparator implements Comparator<College> {
    @Override
    public int compare(College c1, College c2) {
        // Reversed comparison for descending order
        return Integer.compare(c2.getTotalStudents(), c1.getTotalStudents());
    }
}

public class Main {
    public static void main(String[] args) {
        List<College> colleges = new ArrayList<>();
        colleges.add(new College("IIT Bombay", 3, 10000));
        colleges.add(new College("IIT Madras", 1, 9000));
        colleges.add(new College("BITS Pilani", 25, 12000));
        colleges.add(new College("IIT Delhi", 2, 11000));

           
    }
}