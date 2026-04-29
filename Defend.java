public class Defend extends Card {
    public Defend() {
        this.name = "Defend";
        this.cost = 1;
    }

    @Override
    public void play(Player player, Enemy enemy) {
        int block = 5;
        player.addBlock(block);
        System.out.println("Defend: +" + block + " block.");
    }
}
