public class T1Tester {

    public static boolean compare(Student s, Teacher t) {
        return s.getClass().equals(t.getClass());
    }

    public static boolean isClass(Student s) {
        return Person.class.isInstance(s);
    }

    public static void main(String[] args) {
        Student student = new Student("Orion", "25007539");
        Teacher teacher = new Teacher("Ms. Azah", "T001");

        System.out.println("Student and Teacher belong to the same class: " + compare(student, teacher));
        System.out.println("Student is a descendant of Person: " + isClass(student));
    }
}
