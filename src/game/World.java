package game;

import java.awt.Point;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import game.animals.Human;
import game.plants.*;

public class World implements java.io.Serializable {
    private List<Organism> organismList;
    private int x_map;
    private int y_map;
    private boolean isHex;
    private List<String> logsy;
    private Random random;

    public World(int x, int y, boolean isHex) {
        this.x_map = x;
        this.y_map = y;
        this.isHex = isHex;
        this.organismList = new ArrayList<>();
        this.logsy = new ArrayList<>();
        this.random = new Random();
        addOrganism(new Grass(this, 0, 2, 2));
        addOrganism(new Belladona(this, 0, 15, 10));
        addOrganism(new Guarana(this, 0, 5, 5));
        addOrganism(new SosnowskyHogweed(this, 0, 10, 10));
        addOrganism(new SowThistle(this, 0, 1, 10));
    }

    public void addOrganism(Organism org) {
        organismList.add(org);
    }

    public void removeOrganism(Organism org) {
        for (int i = 0; i < organismList.size(); i++) {
            if (organismList.get(i) == org) {
                organismList.set(i, null);
                break;
            }
        }
    }

    public List<Point> getLocNeighbour(int x, int y) {
        List<Point> neighbors = new ArrayList<>();
        if (!isHex) {
            int[] dx = {0, 1, 0, -1, 1, 1, -1, -1};
            int[] dy = {-1, 0, 1, 0, -1, 1, 1, -1};
            int number_of_directions = 8;
            for (int i = 0; i < number_of_directions; i++) {
                neighbors.add(new Point(x + dx[i], y + dy[i]));
            }
        } else {
            if (y % 2 == 0) {
                neighbors.add(new Point(x - 1, y - 1));
                neighbors.add(new Point(x, y - 1));
                neighbors.add(new Point(x + 1, y));
                neighbors.add(new Point(x, y + 1));
                neighbors.add(new Point(x - 1, y + 1));
                neighbors.add(new Point(x - 1, y));
            } else {
                neighbors.add(new Point(x, y - 1));
                neighbors.add(new Point(x + 1, y - 1));
                neighbors.add(new Point(x + 1, y));
                neighbors.add(new Point(x + 1, y + 1));
                neighbors.add(new Point(x, y + 1));
                neighbors.add(new Point(x - 1, y));
            }
        }
        return neighbors;
    }

    public Point isPosFree(int x, int y) {
        List<Point> potentialFree = getLocNeighbour(x, y);
        int size = potentialFree.size();
        int startIndex = random.nextInt(size);

        for (int i = 0; i < size; i++) {
            int curr_index = (startIndex + i) % size;
            Point p = potentialFree.get(curr_index);
            if (isIn(p.x, p.y) && getOrganism(p.x, p.y) == null) {
                return p;
            }
        }
        return null;
    }

    public boolean isIn(int test_X, int test_Y) {
        if (test_X < x_map && test_X >= 0 && test_Y < y_map && test_Y >= 0) return true;
        return false;
    }

    public Organism getOrganism(int checkX, int checkY) {
        for (int i = 0; i < organismList.size(); i++) {
            Organism org = organismList.get(i);
            if (org != null && org.getX() == checkX && org.getY() == checkY) {
                return org;
            }
        }
        return null;
    }

    public void addMessage(String log) {
        logsy.add(log);
    }

    public void clearMessage(){this.logsy.clear();}

    public void makeTurn() {
        logsy.clear();

        organismList.sort((Organism a, Organism b) -> {
            if (a == null || b == null) return 0;
            if (a.getInitiative() != b.getInitiative())
                return Integer.compare(b.getInitiative(), a.getInitiative());
            return Integer.compare(b.getAge(), a.getAge());
        });

        int currentSize = organismList.size();
        for (int i = 0; i < currentSize; i++) {
            Organism org = organismList.get(i);
            if (org != null) org.action();
        }

        for (int i = 0; i < currentSize; i++) {
            if (organismList.get(i) != null) {
                organismList.get(i).incrementAge();
            }
        }

        List<Organism> remain = new ArrayList<>();
        for (int i = 0; i < organismList.size(); i++) {
            if (organismList.get(i) != null) {
                remain.add(organismList.get(i));
            }
        }
        organismList = remain;
    }

    public Human getHuman()
    {
        for(Organism o : organismList)
        {
            if(o instanceof Human)
            {
                return (Human) o;
            }
        }
        return null;
    }

    public void saveGame(String filename)
    {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename)))
        {
            oos.writeObject(this);
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    public static World loadGame(String filename)
    {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename)))
        {
            return (World) ois.readObject();
        }
        catch (IOException | ClassNotFoundException e)
        {
            e.printStackTrace();
            return null;
        }
    }



    public int getX_map() { return x_map; }
    public int getY_map() { return y_map; }
    public boolean isHex() { return isHex; }
    public List<String> getLogs() { return logsy; }
    public List<Organism> getOrganisms() { return organismList; }
}