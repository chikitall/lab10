package университет;

import java.util.List;

public final class Преподаватель extends НаучныйСотрудник {
    private final List<Курс> курсы;

    public Преподаватель(String социальныйКод, String имя, String электроннаяПочта,
                    String областьИсследований, List<Кафедра> кафедры, List<Курс> курсы) {
        super(социальныйКод, имя, электроннаяПочта, областьИсследований, кафедры);
        this.курсы = List.copyOf(курсы);
        if (this.курсы.isEmpty()) {
            throw new IllegalArgumentException("У преподавателя должен быть хотя бы один курс.");
        }
    }

    public List<Курс> курсы() { return курсы; }
}
