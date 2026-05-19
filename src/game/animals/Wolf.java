package game.animals;
import game.Animal;
import game.World;
import game.Organism;

public class Wolf extends Animal {

    public Wolf(World world, int age, int x, int y) {
        super(world, 0, 5, 9, x, y);
    }

    @Override
    public String getSpecies() {
        return "Wolf";
    }

    @Override
    public Organism cloneOrganism(int child_X, int child_Y) {
        return new Wolf(this.world, 0, child_X, child_Y);
    }
}
