package game;

import game.Organism;
import game.World;
import game.animals.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentEvent;
import java.util.List;

public class GameWindow extends JFrame {
    private World world;
    private int height;
    private boolean w_type;
    private int width; // Poprawione na width
    private JPanel board;
    private JTextArea logs;

    public GameWindow(World world, int w, int h , boolean which_type) {
        this.world = world;
        this.width = w;
        this.height = h;
        this.w_type = which_type;


        setTitle("Simulations of the world");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        initializeComponents();
        setupKeyListener();

        setVisible(true);
        drawBoard();
    }

    private void two_D_grid(){
        board = new JPanel();
        board.setLayout(new GridLayout(height, width));

        for (int i = 0; i < height * width; i++) {
            JButton place = new JButton("");
            place.setFocusable(false);
            place.setBackground(Color.WHITE);

            place.setOpaque(true);
            place.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            final int x = i % width;
            final int y = i / width;

            place.addActionListener(e -> {
                handleWithClick(x , y);
                addLog("This cell has been clicked: [" + x + ", " + y + "]");
            });
            board.add(place);
        }
        add(board, BorderLayout.CENTER);
    }

    private void side_and_log_area()
    {
// side panel
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BorderLayout());
        sidePanel.setPreferredSize(new Dimension(300, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3 ,1));

        JButton nextRoundButton = new JButton("Next turn");
        nextRoundButton.setPreferredSize(new Dimension(0, 50));
        nextRoundButton.setFocusable(false);
        nextRoundButton.addActionListener(e->{
            Human human = world.getHuman();
            if(human != null)
            {
                human.setDirection(-1);
            }
            world.makeTurn();
            addLog("Next round has been started");
            drawBoard();
        });
        sidePanel.add(nextRoundButton, BorderLayout.NORTH);



        //save button
        JButton saveButton = new JButton("Save a Game");
        saveButton.setFocusable(false);
        saveButton.addActionListener(e->{
            if(!world.isHex())
                world.saveGame("save.dat");
            else
                world.saveGame("saveSquare.dat");
            logs_from_world();
        });

        //load button
        JButton loadButton = new JButton("Load Game");
        loadButton.setFocusable(false);
        loadButton.addActionListener(e->{
            World loadWorld;
            if(!world.isHex())
            {
                loadWorld = World.loadGame("save.dat");
            }
            else
            {
                loadWorld = World.loadGame("saveSquare.dat");
            }
            if(loadWorld != null)
            {
                this.world = loadWorld;
                logs_from_world();
                drawBoard();
            }
            else
                addLog("It is no possible to load");

        });
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        sidePanel.add(buttonPanel , BorderLayout.SOUTH);


        logs = new JTextArea();
        logs.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logs);
        sidePanel.add(scrollPane, BorderLayout.CENTER);

        add(sidePanel, BorderLayout.EAST);
    }

    private void hex_grid() {
        board = new JPanel();
        board.setLayout(null);

        for (int y = 0 ; y < height ; y++)
        {
            for (int x = 0 ; x < width ; x++)
            {
                HexButton hex_place = new HexButton();
                hex_place.setFocusable(false);
                final int final_X = x;
                final int final_Y = y;
                hex_place.addActionListener(e -> {
                    handleWithClick(final_X , final_Y);
                    addLog("This hexagon has been clicked : [" + final_X + ", " + final_Y + "]");
                });
                board.add(hex_place);
            }
        }
//dodaje to zeby zminiało sie dynamiczenie przy powiekszaniu ekranu
        board.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e)
            {
                int PanelWidth = board.getWidth();
                int panelHeigh = board.getHeight();
                if(PanelWidth == 0 || panelHeigh == 0) return ;
                int dynamic_change_in_weight = PanelWidth/width;
                int dynamic_height = (int) (panelHeigh / (height * 0.75));
                int i_ndex = 0;
                for (int y = 0 ; y < height ; y++)
                {
                    for (int x = 0 ; x < width ; x++)
                    {
                        Component comp = board.getComponent(i_ndex);
                        int pixelX = x * dynamic_change_in_weight;
                        if (y % 2 != 0) {
                            pixelX = pixelX + (dynamic_change_in_weight / 2);
                        }
                        int pixelY = (int) (y * dynamic_height * 0.75);

                        comp.setBounds(pixelX, pixelY, dynamic_change_in_weight, dynamic_height);

                        i_ndex++;
                    }
                }
            }
        });
        add(board, BorderLayout.CENTER);

    }


    private void initializeComponents() {
        if(w_type)
        {
            hex_grid();
        }
        else
        {
            two_D_grid();
        }
        side_and_log_area();

    }

    private void setupKeyListener() {
        this.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                Human human = world.getHuman();
                int keyCode = e.getKeyCode();



                if (human != null) {
                    if(keyCode == java.awt.event.KeyEvent.VK_R)
                    {
                        human.isActive();
                        if(human.getCooldown()<5 && human.getCooldown()> 0)
                           addLog("You cannot use it right now");
                        world.makeTurn();
                        drawBoard();
                        logs_from_world();
                        return;
                    }
                    if (!w_type) {
                        if (keyCode == java.awt.event.KeyEvent.VK_W) human.setDirection(0);
                        else if (keyCode == java.awt.event.KeyEvent.VK_D) human.setDirection(1);
                        else if (keyCode == java.awt.event.KeyEvent.VK_S) human.setDirection(2);
                        else if (keyCode == java.awt.event.KeyEvent.VK_A) human.setDirection(3);
                    } else {
                        if (keyCode == java.awt.event.KeyEvent.VK_Q) human.setDirection(0);
                        else if (keyCode == java.awt.event.KeyEvent.VK_W) human.setDirection(1);
                        else if (keyCode == java.awt.event.KeyEvent.VK_S) human.setDirection(2);
                        else if (keyCode == java.awt.event.KeyEvent.VK_X) human.setDirection(3);
                        else if (keyCode == java.awt.event.KeyEvent.VK_Z) human.setDirection(4);
                        else if (keyCode == java.awt.event.KeyEvent.VK_A) human.setDirection(5);
                    }

                    if (human.getDirection() != -1) {
                        world.makeTurn();
                        logs_from_world();
                        addLog("Human moved.");
                        drawBoard();
                        return;
                    }
                }

                if (keyCode == java.awt.event.KeyEvent.VK_N) {
                    if (human != null) {
                        human.setDirection(-1);
                    }
                    world.makeTurn();
                    logs_from_world();
                    addLog("--- New turn has been started .---");
                    drawBoard();
                }
            }
        });


        this.setFocusable(true);
        this.requestFocusInWindow();
    }

    private void logs_from_world()
    {
        List<String> words = world.getLogs();
        if(words!=null)
        {
            for(String msg : words)
            {
                addLog(msg);
            }
        }
        world.clearMessage();
    }

    public void addLog(String message) {
        logs.append(message + "\n");
// Automatyczne przewijanie na dół
        logs.setCaretPosition(logs.getDocument().getLength());
    }

    public void handleWithClick(int x , int y)
    {
        if(world.getOrganism(x , y)!= null)
        {
            addLog("This place is occupied");

        }
        else
        {
            String options[] = {"Human", "Wolf", "Sheep", "Fox", "Turtle", "Antelope"};

            String choice = (String) JOptionPane.showInputDialog(
                    this,
                    "choose Oranism to spawn",
                    "Spawner",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );
            if(choice != null )
            {
                switch (choice)
                {
                    case "Human":
                        if(world.getHuman()!= null)
                        {addLog("Human already existed");
                            return;}
                        else {
                            world.addOrganism(new Human(world, 0, x, y));
                        }
                        break;
                    case "Wolf":
                        world.addOrganism(new Wolf(world, 0, x, y));
                        break;
                    case "Sheep":
                        world.addOrganism(new Sheep(world, 0, x, y));
                        break;
                    case "Fox":
                        world.addOrganism(new Fox(world, 0, x, y));
                        break;
                    case "Turtle":
                        world.addOrganism(new Turtle(world, 0, x, y));
                        break;
                    case "Antelope":
                        world.addOrganism(new Antelope(world, 0, x, y));
                        break;
                }
                addLog(choice +"is a new player ona board");
                drawBoard();
            }
        }
    }
    public void drawBoard() {
        for (Component comp : board.getComponents()) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                button.setText("");
                button.setBackground(Color.WHITE);

                if (world.isHex()) {
                    button.setOpaque(false);
                    button.setContentAreaFilled(false);
                    button.setBorderPainted(false);
                } else {
                    button.setOpaque(true);
                    button.setContentAreaFilled(false);
                    button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                }
            }
        }

        for (Organism org : world.getOrganisms()) {
            if (org == null) continue;

            int x = org.getX();
            int y = org.getY();
            int index = y * width + x;

            if (index >= 0 && index < board.getComponentCount()) {
                Component comp = board.getComponent(index);

                if (comp instanceof JButton) {
                    JButton button = (JButton) comp;

                    String species = org.getSpecies();

                    button.setText(species.substring(0, 1));
                    button.setForeground(Color.BLACK);

                    if (world.isHex()) {
                        button.setOpaque(false);
                        button.setContentAreaFilled(false);
                        button.setBorderPainted(false);
                    } else {
                        button.setOpaque(true);
                        button.setContentAreaFilled(false);
                        button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    }

                    // Ustawiamy odpowiedni kolor tła
                    switch (species) {
                        case "Human":
                            button.setBackground(Color.BLACK);
                            button.setForeground(Color.WHITE); // Biała litera na czarnym tle
                            break;
                        case "Antelope":
                            button.setBackground(Color.PINK);
                            break;
                        case "Wolf":
                            button.setBackground(Color.RED);
                            break;
                        case "Sheep":
                            button.setBackground(Color.YELLOW);
                            break;
                        case "Turtle":
                            button.setBackground(Color.BLUE);
                            button.setForeground(Color.WHITE);
                            break;
                        case "Belladona":
                            button.setBackground(Color.MAGENTA);
                            break;
                        case "Grass":
                            button.setBackground(Color.GREEN);
                            break;
                        case "SowThistle":
                            button.setBackground(Color.YELLOW);
                            break;
                        case "Guarana":
                            button.setBackground(Color.LIGHT_GRAY);
                            break;
                        case "SosnowskyHogweed":
                            button.setBackground(Color.CYAN);
                            break;
                        default:
                            button.setBackground(Color.DARK_GRAY);
                            break;
                    }
                }
            }
        }
        // Odświeżenie widoku całego panelu
        board.repaint();
    }

}