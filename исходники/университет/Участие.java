package университет;

import java.util.Objects;

public final class Участие {
    private final Проект проект;
    private final int часы;

    public Участие(Проект проект, int часы) {
        this.проект = Objects.requireNonNull(проект);
        if (часы <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным.");
        }
        this.часы = часы;
    }

    public Проект проект() { return проект; }
    public int часы() { return часы; }
}
