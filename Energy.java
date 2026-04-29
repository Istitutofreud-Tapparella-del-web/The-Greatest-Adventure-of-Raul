public class Energy extends Card {
    public Energy() {
        this.name = "Energy";
        this.cost = 0;
    }

    @Override
    public void play(Player player, Enemy enemy) {
        int energy = 1;
        player.addEnergy(energy);
        System.out.println("Energy: +" + energy + " energy.");
    }
}
