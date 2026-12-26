import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Lecturer extends PersonProfile {
    private ArrayList<String> courseNames = new ArrayList<>();
    private ArrayList<String> courseCodes = new ArrayList<>();
    private ArrayList<String> semesters = new ArrayList<>();
    private ArrayList<String> sessions = new ArrayList<>();
    private ArrayList<Double> creditHours = new ArrayList<>();
    private ArrayList<Integer> registeredStudents = new ArrayList<>();
    private String fileName;

    public Lecturer(String name, String gender, String dob, String fileName) {
        super(name, gender, dob);
        this.fileName = fileName;
        loadFile();
    }

    private void loadFile() {
        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                courseNames.add(parts[0].trim());
                courseCodes.add(parts[1].trim());
                semesters.add(parts[2].trim());
                sessions.add(parts[3].trim());
                creditHours.add(Double.parseDouble(parts[4].trim()));
                registeredStudents.add(Integer.parseInt(parts[5].trim()));
            }
        } catch (Exception e) {
            System.out.println("Error reading " + fileName + ": " + e.getMessage());
        }
    }

    public double computeUpdatedCreditHour(int index) {
        int students = registeredStudents.get(index);
        double creditHour = creditHours.get(index);
        double multiplier;
        if (students >= 150) {
            multiplier = 3;
        } else if (students >= 100) {
            multiplier = 2;
        } else if (students >= 50) {
            multiplier = 1.5;
        } else {
            multiplier = 1;
        }
        return creditHour * multiplier;
    }

    public void display() {
        super.display();
        for (int i = 0; i < courseNames.size(); i++) {
            System.out.println("Course Name: " + courseNames.get(i));
            System.out.println("Course Code: " + courseCodes.get(i));
            System.out.println("Semester: " + semesters.get(i));
            System.out.println("Session: " + sessions.get(i));
            System.out.println("Registered Students: " + registeredStudents.get(i));
            System.out.println("Updated Credit Hour: " + computeUpdatedCreditHour(i));
        }
    }
}
