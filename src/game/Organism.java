package game;

import java.awt.*;

public abstract class Organism implements java.io.Serializable {
    protected World world;
    protected int age;
    protected int initiative;
    protected int strength;
    protected int x ;
    protected int y ;
    public Organism(World world , int age , int initiative ,int strength , int x , int y)
    {
        this.age = age ;
        this.initiative = initiative;
        this.strength = strength;
        this.x = x;
        this.y = y;
        this.world = world;
    }
    public int getX() {return x ; }
    public int getY() {return y ; }

    public int getAge() {
        return age;
    }

    public int getInitiative() {
        return initiative;
    }

    public int getStrength() {
        return strength;
    }
    public void setStrength(int strength)
    {
        this.strength = strength;
    }
    public void incrementAge()
    {
        age++;
    }
    public void setPosition(int x , int y)
    {
        this.x = x ;
        this.y = y ;
    }


    //abstarkcyjne dla organiszmow zywych

    public abstract String getSpecies();
    public abstract void action();
    public abstract void collision(Organism victim);
    public abstract Organism cloneOrganism(int child_X , int child_Y);
    public boolean isAnimal() {
        return false;
    }

    public boolean isPoisonous() {
        return false;
    }

    public boolean repelTheAttack(Organism attacker) {
        return false;
    }

    public boolean addStrength(){
        return false;
    }



}
