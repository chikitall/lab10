package университет;

import java.util.List;
import java.util.Objects;

public final class Факультет {
    private final String название;
    private final Сотрудник декан;
    private final List<Кафедра> кафедры;

    public Факультет(String название, Сотрудник декан, List<Кафедра> кафедры) {
        this.название = название;
        this.декан = Objects.requireNonNull(декан);
        this.кафедры = List.copyOf(кафедры);
        if (this.кафедры.isEmpty()) {
            throw new IllegalArgumentException("У факультета должна быть хотя бы одна кафедра.");
        }
    }

    public String название() { return название; }
    public Сотрудник декан() { return декан; }
    public List<Кафедра> кафедры() { return кафедры; }
}
