import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents one student and all the subject marks they've been given.
 * Encapsulation: fields are private, accessed only through methods.
 */
public class Student {

    private String id;
    private String name;
    private Map<String, Integer> marks = new LinkedHashMap<>(); // subjectName -> marks out of 100

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addMark(String subject, int mark) {
        marks.put(subject, mark);
    }

    public Map<String, Integer> getMarks() {
        return marks;
    }

    public int getTotalMarks() {
        int total = 0;
        for (int m : marks.values()) {
            total += m;
        }
        return total;
    }

    public double getPercentage() {
        if (marks.isEmpty()) {
            return 0.0;
        }
        int maxPossible = marks.size() * 100; // assuming every subject is out of 100
        return (getTotalMarks() * 100.0) / maxPossible;
    }

    public String getGrade() {
        double percentage = getPercentage();
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "F";
    }

    public boolean isPass() {
        // A student passes only if every individual subject is 40 or above.
        for (int m : marks.values()) {
            if (m < 40) {
                return false;
            }
        }
        return !marks.isEmpty();
    }

    public void printResult() {
        System.out.println("---------------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("---------------------------------------");
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.printf("%-15s : %d/100%n", entry.getKey(), entry.getValue());
        }
        System.out.println("---------------------------------------");
        System.out.println("Total Marks  : " + getTotalMarks() + "/" + (marks.size() * 100));
        System.out.printf("Percentage   : %.2f%%%n", getPercentage());
        System.out.println("Grade        : " + getGrade());
        System.out.println("Result       : " + (isPass() ? "PASS" : "FAIL"));
        System.out.println("---------------------------------------");
    }
}
