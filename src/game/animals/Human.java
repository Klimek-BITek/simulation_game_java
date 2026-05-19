package game.animals;

import game.Animal;
import game.Organism;
import game.World;

import java.awt.*;
import java.util.List;

public class Human extends Animal {
    public Human(World world, int age, int x, int y) {
        super(world, age, 4, 5, x, y);
    }
    @Override
    public String getSpecies() {
        return "Human";
    }
    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return null;
    }
    //implementacja ruchu

    private int direction = -1;
    public void setDirection(int direction)
    {
        this.direction = direction;
    }
    public int getDirection()
    {
        return direction;
    }

    @Override
    public Point move()
    {
        if(direction==-1)
        {
            return new Point(x , y);

        }
        int newX = x;
        int newY = y;

        if (!world.isHex()) {
            if (direction == 0) newY = y - 1;
            else if (direction == 1) newX = x + 1;
            else if (direction == 2) newY = y + 1;
            else if (direction == 3) newX = x - 1;
        } else {
            if (y % 2 == 0) {
                if (direction == 0) { newX = x - 1; newY = y - 1; }
                else if (direction == 1) { newX = x; newY = y - 1; }
                else if (direction == 2) { newX = x + 1; newY = y; }
                else if (direction == 3) { newX = x; newY = y + 1; }
                else if (direction == 4) { newX = x - 1; newY = y + 1; }
                else if (direction == 5) { newX = x - 1; newY = y; }
            } else {
                if (direction == 0) { newX = x; newY = y - 1; }
                else if (direction == 1) { newX = x + 1; newY = y - 1; }
                else if (direction == 2) { newX = x + 1; newY = y; }
                else if (direction == 3) { newX = x + 1; newY = y + 1; }
                else if (direction == 4) { newX = x; newY = y + 1; }
                else if (direction == 5) { newX = x - 1; newY = y; }
            }
        }

        direction = -1;

        if (world.isIn(newX, newY)) {
            return new Point(newX, newY);
        }
        return new Point(x, y); // Blokada o krawędź
    }
    //superka
    private int cooldown = 0;
    private boolean isAbility = false;

    public void isActive()
    {
        if(cooldown==0 && !isAbility)
        {
            isAbility = true;

        }


    }

    public int getCooldown() {
        return cooldown;
    }

    @Override
    public void action()
    {
        if(isAbility)
        {
            purification();
            world.addMessage("Special ability has been used");
            cooldown = 5;
            isAbility = false ;

        }
        else if(cooldown>0)
        {
            cooldown--;
        }
        super.action();
    }

    public void purification()
    {


            List<Point> neigh = world.getLocNeighbour(this.x , this.y);
            for (Point p : neigh)
            {
                Organism cel = world.getOrganism(p.x , p.y);
                if(cel != null && cel.isAnimal())
                {
                    world.removeOrganism(cel);
                    world.addMessage("Has been slain by aura of PURIFICATON " + cel.getSpecies());
                }


        }

    }

}
