import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ReactionButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ReactionButton extends Actor
{
    /**
     * Act - do whatever the ReactionButton wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public ReactionButton(){
        GreenfootImage image = new GreenfootImage(600,350);
        image.setColor(Color.RED);
        image.fillRect(0,0,600,350);
        setImage(image);
        image.setFont(new Font("Arial Rounded MT Bold",true,false,40));
        image.setColor(Color.WHITE);
        image.drawString("Click to Start",160,180);
    }
    public void changeToGreen(){
        GreenfootImage image = getImage();
        image.setColor(Color.GREEN);
        image.fillRect(0,0,600,350);
        image.setFont(new Font("Arial Rounded MT Bold",true,false,40));
        image.setColor(Color.WHITE);
        image.drawString("CLICK!",230,180);
    }
    public void changeToOrange(){
        GreenfootImage image = getImage();
        image.setColor(Color.ORANGE);
        image.fillRect(0,0,600,350);
        image.setFont(new Font("Arial Rounded MT Bold",true,false,40));
        image.setColor(Color.WHITE);
        image.drawString("Wait...",240,180);
    }
    public void changeToRed(long previousScore){
        GreenfootImage image = getImage();
        image.setColor(Color.RED);
        image.fillRect(0,0,600,350);
        image.setFont(new Font("Arial Rounded MT Bold",true,false,40));
        image.setColor(Color.WHITE);
        image.drawString("Click to Start",160,180);
        if(previousScore != -1){
            image.setFont(new Font("Segoe UI", false, false, 30));
            image.drawString(previousScore + " ms",250,270);
        }
    }
    public void act()
    {
        if (Greenfoot.mouseClicked(this)){
            MyWorld world = (MyWorld)getWorld();
            world.buttonClicked();
        }
    }
}
