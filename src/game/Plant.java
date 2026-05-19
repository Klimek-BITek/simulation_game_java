package game;

import java.awt.Point;
import java.util.Random;

public abstract class Plant extends Organism {

    public Plant(World world, int age, int initiative, int strength, int x, int y) {
        super(world, age, initiative, strength, x, y);
    }

    @Override
    public boolean isAnimal() {
        return false;
    }

    @Override
    public void action() {
        Random rand = new Random();
        int chance = rand.nextInt(100);
        int spreadChance = 2;
        if(chance < spreadChance)
        {
            Point free_place = world.isPosFree(this.x , this.y);
            if(free_place !=null)
            {
                Organism new_plant = this.cloneOrganism(free_place.x, free_place.y);
                world.addOrganism(new_plant);
                world.addMessage(this.getSpecies() + "has been spawned");
            }
        }
    }

    @Override
    public void collision(Organism victim) {

    }
}