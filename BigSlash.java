public class BigSlash extends Card{
    public BigSlash() {
        this.name = "BigSlash";
        this.cost = 2;
    }

    @Override
    public void play(Player player, Enemy enemy) {
        int damage = 12;
        enemy.takeDamage(damage);
        System.out.println("BigSlash: " + damage + " danni.");
    }
}
