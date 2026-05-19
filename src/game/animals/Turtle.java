package game.animals;

import game.Animal;
import game.World;
import game.Organism;
import java.util.Random;

public class Turtle extends Animal {

    public Turtle(World world, int age, int x, int y) {
        super(world , age , 1 , 2 ,x , y);
    }

    @Override
    public String getSpecies() {
        return "Turtle";
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Turtle(this.world , 0 , child_X,child_Y);
    }

    @Override
    public void action() {
        Random random = new Random();
        final int bound = 4;
        final int chance = 0;
        int numbers = random.nextInt(bound);
        if(chance == numbers){
            super.action();
        }

    }

    @Override
    public boolean repelTheAttack(Organism attacker) {
        final int max_to_repel = 5;
        return attacker.getStrength() < max_to_repel;
    }
}