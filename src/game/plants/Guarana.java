package game.plants;

import game.Organism;
import game.Plant;
import game.World;

public class Guarana extends Plant {
    public Guarana(World world, int age, int x, int y) {
        super(world, age, 0, 0, x, y);
    }

    @Override
    public String getSpecies() {
        return "Guarana";
    }

    @Override
    public boolean addStrength()
    {
        return true;
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Guarana(this.world , 0 , child_X , child_Y);
    }
}
