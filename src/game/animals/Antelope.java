package game.animals;

import game.Animal;
import game.World;
import game.Organism;
import java.awt.Point;
import java.util.Random;

public class Antelope extends Animal {

    public Antelope(World world, int age, int x, int y) {
        super(world, age, 4, 4, x, y);
    }

    @Override
    public String getSpecies() {
        return "Antelope";
    }

    @Override
    public void action() {
        int newX = x;
        int newY = y;
        Random random = new Random();

        if (!world.isHex()) {
            final int num_of_dir = 4;
            do {
                int dir = random.nextInt(num_of_dir);
                if (dir == 0) { newX = x; newY = y - 2; }
                else if (dir == 1) { newX = x + 2; newY = y; }
                else if (dir == 2) { newX = x; newY = y + 2; }
                else { newX = x - 2; newY = y; }
            } while (!world.isIn(newX, newY));
        } else {
            final int num_of_dir = 6;
            do {
                int dir = random.nextInt(num_of_dir);
                if (y % 2 == 0) {
                    if (dir == 0) { newX = x; newY = y - 2; }
                    else if (dir == 1) { newX = x + 2; newY = y - 2; }
                    else if (dir == 2) { newX = x + 2; newY = y; }
                    else if (dir == 3) { newX = x + 2; newY = y + 2; }
                    else if (dir == 4) { newX = x; newY = y + 2; }
                    else { newX = x - 2; newY = y; }
                } else {
                    if (dir == 0) { newX = x - 2; newY = y - 2; }
                    else if (dir == 1) { newX = x; newY = y - 2; }
                    else if (dir == 2) { newX = x + 2; newY = y; }
                    else if (dir == 3) { newX = x; newY = y + 2; }
                    else if (dir == 4) { newX = x - 2; newY = y + 2; }
                    else { newX = x - 2; newY = y; }
                }
            } while (!world.isIn(newX, newY));
        }

        Organism aim = world.getOrganism(newX, newY);
        if (aim != null) {
            this.collision(aim);
        } else {
            setPosition(newX, newY);
        }
    }

    @Override
    public void collision(Organism victim) {
        Random rand = new Random();
        final int bound = 2;
        final int chance = 0;
        int move_or_not = rand.nextInt(bound);

        if (move_or_not == chance)
        {
            Point free_space = world.isPosFree(this.x, this.y);
            if (free_space != null)
            {
                world.addMessage(this.getSpecies() + " runs away from " + victim.getSpecies());
                this.setPosition(free_space.x, free_space.y);
                return;
            }
        }
        super.collision(victim);
    }

    @Override
    public boolean repelTheAttack(Organism attacker) {
        Random rand = new Random();
        final int bound = 2;
        final int chance  = 0 ;
        if (rand.nextInt(bound) == chance)
        {
            Point free_space = world.isPosFree(this.x, this.y);
            if (free_space != null)
            {
                world.addMessage(this.getSpecies() + " runs away from the attack  " + attacker.getSpecies());
                this.setPosition(free_space.x, free_space.y);
                return true;
            }
        }
        return false;
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Antelope(this.world, 0, child_X, child_Y);
    }
}