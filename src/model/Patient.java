package model;

public class Patient {
    private final int id;
    private final String name;
    private final int age;
    private final String ailment;

    public Patient(int id, String name, int age, String ailment) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.ailment = ailment;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("Patient[id=%d, name='%s', age=%d, ailment='%s']", id, name, age, ailment);
    }
}
