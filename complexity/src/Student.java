import java.util.Objects;

public class Student implements Comparable<Student> {

    private final int id;
    private final String navn;

    public Student(int id, String navn) {
        this.id = id;
        this.navn = navn;
    }

    public int getId() {
        return id;
    }

    public String getNavn() {
        return navn;
    }

    @Override
    public int compareTo(Student andre) {
        return Integer.compare(this.id, andre.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", navn='" + navn + "'}";
    }
}
