package utility;

public class Person {
    private String name;
    private Date dob;

    public Person() {
        this.name = "unknown";
        this.dob = new Date();
    }

    public Person(String name, int dd, int mm, int yy) {
        this.name = name;
        this.dob = new Date(dd, mm, yy);
    }

    public String displayPerson() {
        return String.format("Name: %s Date of birth: %s", this.name, this.dob.display());
    }
}
