package университет;

import java.time.LocalDate;
import java.util.Objects;

public final class Проект {
    private final String название;
    private final LocalDate датаНачала;
    private final LocalDate датаОкончания;

    public Проект(String название, LocalDate датаНачала, LocalDate датаОкончания) {
        this.название = название;
        this.датаНачала = Objects.requireNonNull(датаНачала);
        this.датаОкончания = Objects.requireNonNull(датаОкончания);
        if (датаОкончания.isBefore(датаНачала)) {
            throw new IllegalArgumentException("Окончание проекта раньше его начала.");
        }
    }

    public String название() { return название; }
    public LocalDate датаНачала() { return датаНачала; }
    public LocalDate датаОкончания() { return датаОкончания; }
}
