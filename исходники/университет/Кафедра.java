package университет;

public final class Кафедра {
    private final String название;
    private final String адрес;

    public Кафедра(String название, String адрес) {
        this.название = название;
        this.адрес = адрес;
    }

    public String название() { return название; }
    public String адрес() { return адрес; }
}
