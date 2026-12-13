package университет;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Университет {
    private final List<Факультет> факультеты;
    private final Map<String, Сотрудник> сотрудники = new LinkedHashMap<>();
    private final Map<String, Проект> проекты = new LinkedHashMap<>();

    public Университет(List<Факультет> факультеты, List<Сотрудник> сотрудники, List<Проект> проекты) {
        this.факультеты = List.copyOf(факультеты);
        if (this.факультеты.isEmpty()) {
            throw new IllegalArgumentException("У университета должен быть хотя бы один факультет.");
        }
        for (Сотрудник сотрудник : сотрудники) {
            if (this.сотрудники.putIfAbsent(сотрудник.социальныйКод(), сотрудник) != null) {
                throw new IllegalArgumentException("Социальный код сотрудника повторяется.");
            }
        }
        for (Проект проект : проекты) {
            if (this.проекты.putIfAbsent(проект.название(), проект) != null) {
                throw new IllegalArgumentException("Название проекта повторяется.");
            }
        }
        проверитьСтруктуру();
    }

    private void проверитьСтруктуру() {
        Set<Сотрудник> деканы = new HashSet<>();
        Set<Кафедра> кафедры = new HashSet<>();
        Map<Integer, Курс> курсыПоНомерам = new HashMap<>();
        for (Факультет факультет : факультеты) {
            if (!сотрудники.containsValue(факультет.декан()) || !деканы.add(факультет.декан())) {
                throw new IllegalArgumentException("Декан должен быть сотрудником и возглавлять один факультет.");
            }
            for (Кафедра кафедра : факультет.кафедры()) {
                if (!кафедры.add(кафедра)) {
                    throw new IllegalArgumentException("Кафедра должна принадлежать одному факультету.");
                }
            }
        }
        for (Сотрудник сотрудник : сотрудники.values()) {
            if (сотрудник instanceof НаучныйСотрудник исследователь
                    && !кафедры.containsAll(исследователь.кафедры())) {
                throw new IllegalArgumentException("Сотрудник прикреплён к неизвестной кафедре.");
            }
            if (сотрудник instanceof Преподаватель преподаватель) {
                for (Курс курс : преподаватель.курсы()) {
                    Курс существующийКурс = курсыПоНомерам.putIfAbsent(курс.номер(), курс);
                    if (существующийКурс != null && существующийКурс != курс) {
                        throw new IllegalArgumentException("Номер курса повторяется.");
                    }
                }
            }
        }
    }

    public Участие учестьУчастие(String социальныйКод, String названиеПроекта, int часы) {
        Сотрудник сотрудник = сотрудники.get(социальныйКод);
        if (!(сотрудник instanceof НаучныйСотрудник исследователь)) {
            throw new IllegalArgumentException("Научный сотрудник с таким кодом не найден.");
        }
        Проект проект = проекты.get(названиеПроекта);
        if (проект == null) {
            throw new IllegalArgumentException("Проект с таким названием не найден.");
        }
        if (часы <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным.");
        }
        return исследователь.добавитьУчастие(проект, часы);
    }

    public int числоСотрудников() { return сотрудники.size(); }
    public List<Факультет> факультеты() { return факультеты; }
    public List<Сотрудник> сотрудники() { return List.copyOf(сотрудники.values()); }
    public List<Проект> проекты() { return List.copyOf(проекты.values()); }
}
