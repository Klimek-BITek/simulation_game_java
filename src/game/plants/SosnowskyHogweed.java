package game.plants;

import game.Organism;
import game.Plant;
import game.World;

import java.awt.*;
import java.util.List;

public class SosnowskyHogweed extends Plant {
    public SosnowskyHogweed(World world, int age,  int x, int y) {
        super(world, age, 0, 10, x, y);
    }

    @Override
    public String getSpecies() {
        return "Sosnowsky";
    }


    @Override
    public boolean isPoisonous() {
        return true;
    }


    @Override
    public void action()
    {
        super.action();
        List<Point> neighbour = world.getLocNeighbour(this.x, this.y);
        for (Point p : neighbour)
        {
            Organism victim  = world.getOrganism(p.x , p.y);
            if(victim!=null && victim.isAnimal())
            {
                world.removeOrganism(victim);
                world.addMessage(victim.getSpecies()+ "has been killed by Sosonwosky breath");
            }


        }

    }


    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new SosnowskyHogweed(this.world , 0 , child_X , child_Y);
    }
}
