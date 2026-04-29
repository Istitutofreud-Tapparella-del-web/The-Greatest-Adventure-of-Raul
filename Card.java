public abstract class Card {
    protected String name;
    protected int cost;

    public String getName() { return name; }
    public int getCost() { return cost; }

    public abstract void play(Player player, Enemy enemy);
}
