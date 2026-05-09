import lang.stride.*;
import java.util.*;
import greenfoot.*;

/**
 * 
 */
public class Monkey extends Actor
{

    /**
     * Act - do whatever the Monkey wants to do. This method is called whenever the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        moveAndTurn();
        eat();
    }

    /**
     * 
     */
    public void moveAndTurn()
    {
        if (Greenfoot.isKeyDown("left")) {
            move(-8);
        }
        if (Greenfoot.isKeyDown("right")) {
            move(8);
        }
    }

    /**
     * 
     */
    public void eat()
    {
        Actor banana = getOneIntersectingObject(Banana.class);
        if (banana != null) 
        {
            Greenfoot.playSound("eating.wav");
            ((Jungle)getWorld()).bananaEaten();
            getWorld().removeObject(banana);
        }
    }

    /**
     * 
     */
    public boolean isGameWon()
    {
        World world = getWorld();
        if (world.getObjects(Banana.class).isEmpty()) {
            return true;
        }
        else {
            return false;
        }
    }
}
