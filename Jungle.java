import lang.stride.*;
import java.util.*;
import greenfoot.*;

public class Jungle extends World
{
    private int bananasEaten = 0;
    private int timeLeft = 90;
    private int frameCounter = 0;
    private boolean gameOver = false;
    private boolean gameStarted = false;
    private boolean canRestart = false;
    private GreenfootSound startMusic;
    private GreenfootSound gameMusic;
    private GreenfootSound winMusic;
    private GreenfootSound loseMusic;
    private Monkey startMonkey;
    private Gorilla startGorilla;
    public static final int[] LANE_X = {300, 518, 934};

    public Jungle()
    {
        super(1200, 800, 1);
        startMusic = new GreenfootSound("startmusic.mp3");
        gameMusic = new GreenfootSound("gamemusic.mp3");
        winMusic = new GreenfootSound("winmusic.mp3");
        loseMusic = new GreenfootSound("losemusic.mp3");
        startMusic.playLoop();
        setBackground("startscreen.png");
        showStartScreen();
    }

    private void showStartScreen()
    {
        startMonkey = new Monkey();
        startGorilla = new Gorilla();

        addObject(startMonkey, 350, 560);
        addObject(startGorilla, 850, 560);

        startMonkey.getImage().scale(180, 180);
        startGorilla.getImage().scale(180, 180);

        GreenfootImage bananaImage = new GreenfootImage("bananas.png");
        bananaImage.scale(100, 100);
        getBackground().drawImage(bananaImage, 550, 510);

        GreenfootImage title = new GreenfootImage(
            "Banana Dash",
            90,
            Color.YELLOW,
            new Color(0,0,0,0)
        );

        GreenfootImage names = new GreenfootImage(
            "By Julius, Chester, Ali",
            52,
            Color.WHITE,
            new Color(0,0,0,0)
        );

        GreenfootImage start = new GreenfootImage(
            "Press SPACE to Play",
            58,
            Color.GREEN,
            new Color(0,0,0,0)
        );

        int centerX = getWidth() / 2;

        getBackground().drawImage(title, centerX - title.getWidth() / 2, 120);
        getBackground().drawImage(names, centerX - names.getWidth() / 2, 245);
        getBackground().drawImage(start, centerX - start.getWidth() / 2, 350);
    }

    private void clearStartScreen()
    {
        removeObject(startMonkey);
        removeObject(startGorilla);

        showText("", getWidth() / 2, 210);
        showText("", getWidth() / 2, 260);
        showText("", getWidth() / 2, 330);
    }

    private void prepare()
    {
        Monkey monkey = new Monkey();
        addObject(monkey, LANE_X[1], 691);

        int[] lanes = getRandomTwoLanes();

        Rock rock1 = new Rock();
        addObject(rock1, LANE_X[lanes[0]], 180);

        Rock rock2 = new Rock();
        addObject(rock2, LANE_X[lanes[1]], 220);

        Rock rock3 = new Rock();
        addObject(rock3, LANE_X[lanes[2]], 260);

        spawnBanana();
    }

    public void act()
    {
        if (gameOver && canRestart)
        {
            if (Greenfoot.isKeyDown("space"))
            {
                if (loseMusic != null)
                {
                    loseMusic.stop();
                }
                Greenfoot.setWorld(new Jungle());
            }
            return;
        }
        if (!gameStarted)
        {
            if (Greenfoot.isKeyDown("space"))
            {
                gameStarted = true;
                startMusic.stop();
                gameMusic.playLoop();
                setBackground("Jungle.png");
                clearStartScreen();
                prepare();
            }
            return;
        }

        showText("Bananas: " + bananasEaten, 100, 30);
        showText("Time: " + timeLeft, 100, 60);

        if (!gameOver)
        {
            frameCounter++;

            if (frameCounter >= 60)
            {
                timeLeft--;
                frameCounter = 0;
            }

            if (timeLeft <= 0)
            {
                winGame();
            }
        }
    }

    public void bananaEaten()
    {
        bananasEaten++;

        if (bananasEaten % 10 == 0)
        {
            Rock.setSpeed(Rock.getSpeed() + 1);
        }
        
        spawnBanana();
        
    }

    public void spawnBanana()
    {
        int x = Greenfoot.getRandomNumber(1100) + 50;
        addObject(new Banana(), x, 0);
    }

    private void winGame()
    {
        gameOver = true;

        addObject(new Gorilla(), getWidth() / 2, getHeight() / 2 + 140);

        showText("YOU WIN!", getWidth() / 2, getHeight() / 2 - 60);

        showText("Julius meets Grumpy Gorilla!",
            getWidth() / 2,
            getHeight() / 2);

        showText("Bananas: " + bananasEaten,
            getWidth() / 2,
            getHeight() / 2 + 60);

        gameMusic.stop();
        winMusic.play();
        Greenfoot.stop();
    }

    public void loseGame()
    {
        gameOver = true;
        canRestart = true;

        if (gameMusic != null)
        {
            gameMusic.stop();
        }

        if (loseMusic != null)
        {
            loseMusic.play();
        }

        showText("YOU LOSE!", getWidth() / 2, getHeight() / 2 - 60);
        showText("You hit an obstacle!", getWidth() / 2, getHeight() / 2);
        showText("Press SPACE to Restart", getWidth() / 2, getHeight() / 2 + 60);
    }

    private int[] getRandomTwoLanes()
    {
        int[] lanes = {0, 1, 2};
        for (int i = lanes.length - 1; i > 0; i--)
        {
            int j = Greenfoot.getRandomNumber(i + 1);
            int temp = lanes[i];
            lanes[i] = lanes[j];
            lanes[j] = temp;
        }
        return lanes;
    }

    public int getBananasEaten()
    {
        return bananasEaten;
    }
}
