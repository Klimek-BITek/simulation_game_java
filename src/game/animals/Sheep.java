package game.animals;

import game.Animal;
import game.Organism;
import game.World;

public class Sheep extends Animal {

    public Sheep(World world, int age, int x, int y) {
        super(world, age, 4, 4, x, y);
    }

    @Override
    public String getSpecies() {
        return "Sheep";
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Sheep(world , 0   , child_X , child_Y);
    }
}
