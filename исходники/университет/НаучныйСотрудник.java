package университет;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class НаучныйСотрудник extends Сотрудник {
    private final String областьИсследований;
    private final List<Кафедра> кафедры;
    private final Map<Проект, Участие> записиОбУчастии = new LinkedHashMap<>();

    public НаучныйСотрудник(String социальныйКод, String имя, String электроннаяПочта,
                             String областьИсследований, List<Кафедра> кафедры) {
        super(социальныйКод, имя, электроннаяПочта);
        this.областьИсследований = областьИсследований;
        this.кафедры = List.copyOf(кафедры);
        if (this.кафедры.isEmpty()) {
            throw new IllegalArgumentException("Научный сотрудник должен быть прикреплён к кафедре.");
        }
    }

    public Участие добавитьУчастие(Проект проект, int часы) {
        if (записиОбУчастии.containsKey(проект)) {
            throw new IllegalArgumentException("Участие в этом проекте уже учтено.");
        }
        Участие участие = new Участие(проект, часы);
        записиОбУчастии.put(проект, участие);
        return участие;
    }

    public String областьИсследований() { return областьИсследований; }
    public List<Кафедра> кафедры() { return кафедры; }
    public List<Участие> записиОбУчастии() { return List.copyOf(записиОбУчастии.values()); }
}
