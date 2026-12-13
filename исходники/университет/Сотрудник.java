package университет;

public abstract class Сотрудник {
    private final String социальныйКод;
    private final String имя;
    private final String электроннаяПочта;

    protected Сотрудник(String социальныйКод, String имя, String электроннаяПочта) {
        this.социальныйКод = социальныйКод;
        this.имя = имя;
        this.электроннаяПочта = электроннаяПочта;
    }

    public String социальныйКод() { return социальныйКод; }
    public String имя() { return имя; }
    public String электроннаяПочта() { return электроннаяПочта; }
}
