package game.plants;

import game.Organism;
import game.Plant;
import game.World;

public class Grass extends Plant {
    public Grass(World world, int age, int x, int y) {
        super(world, age, 0, 0, x, y);
    }

    @Override
    public String getSpecies() {
        return "Grass";
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Grass(world , 0 , child_X, child_Y);
    }
}
