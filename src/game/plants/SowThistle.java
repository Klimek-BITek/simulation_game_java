package game.plants;

import game.Organism;
import game.Plant;
import game.World;

public class SowThistle extends Plant {
    public SowThistle(World world, int age, int x, int y) {
        super(world, age, 0, 0, x, y);
    }

    @Override
    public String getSpecies() {
        return "SowThistle";
    }
    @Override
    public void action()
    {
        final int attempts = 3 ;
        for (int i = 0 ; i < attempts ; i++)
        {
            super.action();
        }
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new SowThistle(world ,0 , child_X , child_Y);
    }
}
