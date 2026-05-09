import lang.stride.*;
import java.util.*;
import greenfoot.*;

public class Rock extends Actor
{
    
    protected int x = Greenfoot.getRandomNumber(1100) + 50;
    private static int speed = 1;

    
    static public int getSpeed()
    {
        return speed;
    }

    static public void setSpeed(int newSpeed)
    {
        speed = newSpeed;
    }

    public void act()
    {
        setLocation(getX(), getY() + speed);
        eat();
        if (getY() >= getWorld().getHeight() - 1) {
            respawn();
            return;
        }
    }

    public void respawn()
    {
        int x = Greenfoot.getRandomNumber(1100) + 50;
        setLocation(x, 0);
    }

    public void eat()
    {
        Actor monkey = getOneIntersectingObject(Monkey.class);
        if (monkey != null) 
        {
            getWorld().removeObject(monkey);
            ((Jungle)getWorld()).loseGame();
        }
    }
    }
