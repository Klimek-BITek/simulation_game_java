import javax.swing.*;

import game.GameWindow;
import game.World;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
                    Object[] options = {"2D world" , "hex world"};

                    int choice = JOptionPane.showOptionDialog(null,"Choose type of the world",
                            "Simulation game",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            options,
                            options[0]

                    );


                    if(choice == 0 )
                    {
                        World world = new World(20, 20, false);
                        new GameWindow(world,20 , 20 , false);//lasy will be true
                    }


                    else if (choice == 1)
                    {
                        World world = new World(20, 20, true);
                        new GameWindow(world,20 , 20 , true ); //tutaj bedzie treu tam false
                    }

                    else
                        System.exit(0);
                }


        );
    }
}

