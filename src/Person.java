import java.util.Objects;

public class Person {
    String namn;

    public Person(String namn) {
        this.namn = namn;
    }

    public String getNamn() {
        return namn;
    }

    // Behövs för att retainAll/removeAll ska fungera med Set
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person p = (Person) o;
        return Objects.equals(namn, p.namn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(namn);
    }

    @Override
    public String toString() {
        return namn;
    }
}
