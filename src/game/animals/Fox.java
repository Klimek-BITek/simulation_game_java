package game.animals;

import game.Animal;
import game.Organism;
import game.World;

import java.awt.*;

public class Fox extends Animal {
    public Fox(World world, int age, int x, int y) {
        super(world, age, 7, 3, x, y);
    }

    @Override
    public String getSpecies() {
        return "Fox";
    }

    @Override
    public void action()
    {
        Point next_move  = super.move();
        Organism aim = world.getOrganism(next_move.x, next_move.y);
        if(aim != null)
        {
            if(aim.getStrength() <= this.getStrength())
            {
                super.collision(aim);
            }
        }
        else
        {
            setPosition(next_move.x, next_move.y);
        }


    }


    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Fox(this.world , 0 , child_X , child_Y);
    }
}
