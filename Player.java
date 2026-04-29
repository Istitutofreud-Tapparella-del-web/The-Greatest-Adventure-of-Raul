import java.util.*;

public class Player {
    private int maxHp = 50;
    private int hp = 50;
    private int block = 0;
    private int energy = 3;

    private List<Card> drawPile = new ArrayList<>();
    private List<Card> discardPile = new ArrayList<>();
    private List<Card> hand = new ArrayList<>();

    public Player() {
        for (int i = 0; i < 5; i++) {
            drawPile.add(new Strike());
            drawPile.add(new Defend());
            drawPile.add(new Energy());
            drawPile.add(new BigSlash());
        }
        Collections.shuffle(drawPile);
    }

    public int getHp() { return hp; }
    public int getBlock() { return block; }
    public int getEnergy() { return energy; }
    public List<Card> getHand() { return hand; }

    public void startTurn() {
        block = 0;
        energy = 3;
        drawCards(5 - hand.size());
    }

    public void endTurn() {
        discardPile.addAll(hand);
        hand.clear();
    }

    private void drawCards(int n) {
        for (int i = 0; i < n; i++) {
            if (drawPile.isEmpty()) {
                if (discardPile.isEmpty()) return;
                drawPile.addAll(discardPile);
                discardPile.clear();
                Collections.shuffle(drawPile);
            }
            hand.add(drawPile.remove(drawPile.size() - 1));
        }
    }

    public boolean playCard(int index, Enemy enemy) {
        if (index < 0 || index >= hand.size()) return false;
        Card c = hand.get(index);
        if (c.getCost() > energy) {
            System.out.println("Energia insufficiente");
            return false;
        }
        energy -= c.getCost();
        c.play(this, enemy);
        discardPile.add(c);
        hand.remove(index);
        return true;
    }

    public void takeDamage(int dmg) {
        int remaining = dmg - block;
        if (remaining < 0) remaining = 0;
        block -= dmg;
        if (block < 0) block = 0;
        hp -= remaining;
        if (hp < 0) hp = 0;
    }

    public void addBlock(int amount) {
        block += amount;
    }
    public void addEnergy(int En){
        energy += En;
    }

    public boolean isDead() {
        return hp <= 0;
    }
}

