import lang.stride.*;
import java.util.*;
import greenfoot.*;

public class Banana extends Actor
{

    public void act()
    {
        setLocation (getX(),getY() +5);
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
    
    }

