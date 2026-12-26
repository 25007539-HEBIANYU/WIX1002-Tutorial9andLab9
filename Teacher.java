public class Teacher extends Person {
    private String staffId;

    public Teacher(String name, String staffId) {
        super(name);
        this.staffId = staffId;
    }

    public String getStaffId() {
        return staffId;
    }
}
