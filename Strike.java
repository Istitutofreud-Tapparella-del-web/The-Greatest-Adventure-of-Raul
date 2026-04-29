public class Strike extends Card {
    public Strike() {
        this.name = "Strike";
        this.cost = 1;
    }

    @Override
    public void play(Player player, Enemy enemy) {
        int damage = 6;
        enemy.takeDamage(damage);
        System.out.println("Strike: " + damage + " danni.");
    }
}
