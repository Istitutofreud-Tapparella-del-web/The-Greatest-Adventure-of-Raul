import java.util.Random;

public class Enemy {
    private int maxHp = 40;
    private int hp = 40;
    private int block = 0;
    private String nextIntent = "ATTACK";
    private Random random = new Random();

    public int getHp() { return hp; }
    public int getBlock() { return block; }
    public String getNextIntent() { return nextIntent; }

    public void decideNextIntent() {
        nextIntent = random.nextBoolean() ? "ATTACK" : "BLOCK";
    }

    public void act(Player player) {
        if (nextIntent.equals("ATTACK")) {
            int dmg = 8;
            player.takeDamage(dmg);
        } else {
            int blk = 6;
            block += blk;
        }
        decideNextIntent();
    }

    public void takeDamage(int dmg) {
        int remaining = dmg - block;
        if (remaining < 0) remaining = 0;
        block -= dmg;
        if (block < 0) block = 0;
        hp -= remaining;
        if (hp < 0) hp = 0;
    }

    public boolean isDead() {
        return hp <= 0;
    }
}
