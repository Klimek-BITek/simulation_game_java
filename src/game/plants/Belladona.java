package game.plants;

import game.Organism;
import game.Plant;
import game.World;

public class Belladona extends Plant {
    public Belladona(World world, int age, int x, int y) {
        super(world, age, 0, 99, x, y);
    }

    @Override
    public String getSpecies() {
        return "Belladona";
    }
    @Override
    public boolean isPoisonous()
    {
        return true;
    }
    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Belladona(this.world , 0 , child_X , child_Y);
    }
}
