package game;

import java.awt.Point;
import java.util.List;
import java.util.Objects;
import java.util.Random;


public abstract class Animal extends Organism {

    public Animal(World world, int age, int initiative, int strength, int x, int y) {
        super(world, age, initiative, strength, x, y);
    }

    @Override
    public boolean isAnimal() {
        return true;
    }

    public Point move()
    {
        int newX = x ;
        int newY = y;
        Random random = new Random();

        if(!world.isHex())
        {
            final int num_of_dir = 4;
            do
            {
                int dir = random.nextInt(num_of_dir);
                if (dir == 0) {
                    newX = x;
                    newY = y - 1;
                }
                else if (dir == 1) {
                    newX = x + 1;
                    newY = y;
                }
                else if (dir == 2) {
                    newX = x;
                    newY = y + 1;
                }
                else {
                    newX = x-1;
                    newY = y;
                }
            }while (!world.isIn(newX , newY));

        }
        else
        {
            final int num_of_dir = 6;
            do{
                int dir = random.nextInt(num_of_dir);
                if (y % 2 == 0) {
                    if (dir == 0) { newX = x - 1; newY = y - 1; }
                    else if (dir == 1) { newX = x; newY = y - 1; }
                    else if (dir == 2) { newX = x + 1; newY = y; }
                    else if (dir == 3) { newX = x; newY = y + 1; }
                    else if (dir == 4) { newX = x - 1; newY = y + 1; }
                    else { newX = x - 1; newY = y; }
                } else {
                    if (dir == 0) { newX = x; newY = y - 1; }
                    else if (dir == 1) { newX = x + 1; newY = y - 1; }
                    else if (dir == 2) { newX = x + 1; newY = y; }
                    else if (dir == 3) { newX = x + 1; newY = y + 1; }
                    else if (dir == 4) { newX = x; newY = y + 1; }
                    else { newX = x - 1; newY = y; }
                }

            }while (!world.isIn(newX , newY));
        }
        return new Point(newX , newY);
    }

    @Override
    public void action() {


        Point nextPos = this.move();
        if (nextPos.x == this.x && nextPos.y == this.y) {
            return;
        }
        Organism aim = world.getOrganism(nextPos.x,  nextPos.y);
        if(aim != null)
        {
            this.collision(aim);
        }
        else
            setPosition(nextPos.x,  nextPos.y) ;

    }

    @Override
    public void collision(Organism victim) {
        final int minor_age = 0 ;
        if(Objects.equals(this.getSpecies(), victim.getSpecies()))
        {
            if(this.age>minor_age && victim.age > minor_age)
            {
                Point place_to_born = world.isPosFree(this.x , this.y);
                if (place_to_born == null) {
                    place_to_born = world.isPosFree(victim.getX(), victim.getY());
                }
                if(place_to_born != null)
                {
                   Organism child = this.cloneOrganism(place_to_born.x, place_to_born.y);
                   world.addOrganism(child);
                   world.addMessage(child.getSpecies() + "has born");
                }
            }

        }
        else
        {
            if(victim.repelTheAttack(this))
            {
                world.addMessage("Turtle repels the attack "+this.getSpecies());
                return ;
            }
            else {
                if(this.getStrength() >= victim.getStrength())
                {

                    if(victim.isPoisonous())
                    {
                        world.removeOrganism(victim);
                        world.removeOrganism(this);
                        world.addMessage(this.getSpecies() +" has beed killed because of posion " +
                                "and " + victim.getSpecies()+ "dead too" );
                    }
                    if(victim.addStrength())
                    {
                        int newS = this.strength+3;
                        setStrength(newS);
                        world.removeOrganism(victim);
                        this.setPosition(victim.getX(), victim.getY());
                        world.addMessage(this.getSpecies()+" have got 3 more power");
                    }
                    else
                    {
                        world.removeOrganism(victim);
                        this.setPosition(victim.getX() , victim.getY());
                        world.addMessage(victim.getSpecies() + "has been slain");
                    }

                }
                else
                {

                    world.removeOrganism(this);
                    world.addMessage(this.getSpecies() + "has been slain");
                }
            }
        }
    }
}