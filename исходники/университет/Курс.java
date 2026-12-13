package университет;

public final class Курс {
    private final int номер;
    private final String название;
    private final int часовВНеделю;

    public Курс(int номер, String название, int часовВНеделю) {
        if (номер <= 0 || часовВНеделю <= 0) {
            throw new IllegalArgumentException("Номер курса и недельная нагрузка должны быть положительными.");
        }
        this.номер = номер;
        this.название = название;
        this.часовВНеделю = часовВНеделю;
    }

    public int номер() { return номер; }
    public String название() { return название; }
    public int часовВНеделю() { return часовВНеделю; }
}
