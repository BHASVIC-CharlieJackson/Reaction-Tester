import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    private boolean waitingForStart = false;
    private boolean waitingForReaction = false;
    private int waitTime;
    private ReactionButton reactionButton;
    private long switchTime;
    private long previousScore = -1;
    private long fastestTime = -1;
    private long totalReactionTime = 0;
    private int attempts = 0;
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public void buttonClicked(){
        if (!waitingForStart && !waitingForReaction){
            waitingForStart = true;
            waitTime = Greenfoot.getRandomNumber(540) + 60;
            reactionButton.changeToOrange();
            System.out.println("test started");
        }
        else if(waitingForStart){
            reactionButton.changeToRed(previousScore);
            waitingForStart = false;
            System.out.println("Too Early");
        }
        else if(waitingForReaction){
            long reactionTime = System.currentTimeMillis() - switchTime;
            totalReactionTime += reactionTime;
            attempts++;
            System.out.println("Reaction time: " + reactionTime + " ms");
            if (fastestTime == -1 || reactionTime < fastestTime){
                fastestTime = reactionTime;
            }
            showScores();
            previousScore = reactionTime;
            reactionButton.changeToRed(previousScore);
            waitingForReaction = false;
        }
    }
    public void showScores(){
        if (attempts > 0){
            long average = totalReactionTime/attempts;
            showText("Fastest: " + fastestTime + " ms", 170, 380);
            showText("Average: " + average + " ms", 430, 380);
        }
    }
    public void act(){
        if(waitingForStart){
            waitTime--;
            if(waitTime<=0){
                reactionButton.changeToGreen();
                switchTime = System.currentTimeMillis();
                waitingForStart = false;
                waitingForReaction = true;
            }
        }
    }
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        prepare();
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        reactionButton = new ReactionButton();
        addObject(reactionButton,308,164);
        reactionButton.setLocation(300,174);
    }
}
