package collect;

public class Game extends Item {

    private String platform;

    public Game(int id, String title, int year, int rating, String status, String platform) {
        super(id, title, year, rating, status);
        this.platform = platform;
    }

    @Override
    public String getType() { return "Game"; }

    @Override
    public String getExtraLabel() { return "Platform"; }

    @Override
    public String getExtra() { return platform; }

    @Override
    public void setExtra(String extra) { this.platform = extra; }
}