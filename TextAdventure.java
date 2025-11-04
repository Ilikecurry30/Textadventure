import java.util.*;

public class TextAdventure 
{
  FancyConsole console;
  Scanner inScanner;
  Player ourHero;

  public TextAdventure()
  {
    console = new FancyConsole("Great Text Adventure!", 600, 600);
    inScanner = new Scanner(System.in);
    ourHero = new Player("Bob", 100, 0);
  }

  public void play()
  {
    String input;
    console.setImage("Setting1.jpg");

    // ask the user for their name.
    System.out.println("What is your name?\n");
    input = inScanner.nextLine();
    ourHero.changeName(input);

    // describe the starting situation
    System.out.println(
      "You wake up to find yourself on the edge of a shadowy forest with the sun nearly set.\n" +
      "You see what looks like a city in the distance.\n" +
      "What would you like to do?\n" +
      "city: go towards the city\n" +
      "forest: turn around and re-enter the forest\n" +
      "nap: go back to sleep\n" +
      ourHero.getName() + ": "
    );

    input = inScanner.nextLine();
    console.setImage("distantcity.jpg");

    if (input.equals("city"))
    {
      enterZone1();
    }
    else if (input.equals("forest"))
    {
      enterZone2();
    }
    else
    {
      enterZone3();
    }
  }

  private void enterZone1()
  {
    console.setImage("Options.jpg");

    System.out.println(
      "You arrive at the city gates. Guards are watching you carefully.\n" +
      "What do you do?\n" +
      "inn: enter the inn\n" +
      "market: visit the market\n" +
      "fight: challenge a guard\n" +
      ourHero.getName() + ": "
    );

    String choice = inScanner.nextLine();

    if (choice.equals("inn"))
    {
      enterZone4();
    }
    else if (choice.equals("market"))
    {
      enterZone5();
    }
    else
    {
      enterZone6();
    }
  }

  private void enterZone2()
  {
    console.setImage("Darkforest.jpg");
    System.out.println("You walk into the dark forest. You hear growling nearby.\nDo you fight or run?");
    String action = inScanner.nextLine();

    if (action.equals("fight"))
    {
      int outcome = (int)(Math.random() * 2);
      if (outcome == 1)
      {
        System.out.println("You defeated the wolf!");
        ourHero.defeatMonster();
        ourHero.setGold(ourHero.getGold() + 5);
        enterZone1();
      }
      else
      {
        System.out.println("The wolf bites you!");
        ourHero.setHealth(ourHero.getHealth() - 20);
        enterZone3();
      }
    }
    else if (action.equals("run"))
    {
      System.out.println("You run away safely.");
      enterZone1();
    }
    else
    {
      System.out.println("You freeze in fear and lose some health!");
      ourHero.setHealth(ourHero.getHealth() - 10);
      enterZone3();
    }
  }

  private void enterZone3()
  {
    console.setImage("image.jpg");

    System.out.println("You find a quiet campsite. You can rest or explore further.\nrest or explore?");
    String choice = inScanner.nextLine();

    if (choice.equals("rest"))
    {
      ourHero.setHealth(ourHero.getHealth() + 10);
      System.out.println("You feel better after resting.");
      enterZone1();
    }
    else if (choice.equals("explore"))
    {
      enterZone2();
    }
    else
    {
      System.out.println("You waste time doing nothing.");
      enterZone1();
    }
  }

  private void enterZone4()
  {
    console.setImage("inn.jpg");
    System.out.println("Inside the inn, you can buy food for 5 gold or talk to travelers.\nfood or talk?");
    String choice = inScanner.nextLine();

    if (choice.equals("food") && ourHero.getGold() >= 5)
    {
      System.out.println("You eat and recover some health.");
      ourHero.setGold(ourHero.getGold() - 5);
      ourHero.setHealth(ourHero.getHealth() + 15);
      enterZone1();
    }
    else if (choice.equals("talk"))
    {
      System.out.println("A traveler tells you about treasure in the mountains.");
      enterZone5();
    }
    else
    {
      System.out.println("You can’t afford food, so you leave.");
      enterZone1();
    }
  }

  private void enterZone5()
  {
    console.setImage("Mountainpath.jpg");
    System.out.println("You climb a mountain path and find a treasure chest! Open it? yes or no");
    String choice = inScanner.nextLine();

    if (choice.equals("yes"))
    {
      int goldFound = (int)(Math.random() * 2);
      if (goldFound == 1)
      {
        System.out.println("You found 10 gold!");
        ourHero.setGold(ourHero.getGold() + 10);
      }
      else
      {
        System.out.println("The chest was empty!");
      }
      enterZone6();
    }
    else if (choice.equals("no"))
    {
      System.out.println("You ignore the chest and head back down.");
      enterZone1();
    }
    else
    {
      System.out.println("You trip and roll back down the mountain.");
      ourHero.setHealth(ourHero.getHealth() - 5);
      enterZone1();
    }
  }

  private void enterZone6()
  {
    console.setImage("Dragon.jpg");
    System.out.println("You enter a dragon’s den! The Great Dragon roars. Do you attack or run?");
    String action = inScanner.nextLine();

    if (!action.equals("run"))
    {
      System.out.println("The dragon burns you with fire! You die.");
      ourHero.setHealth(0);
      gameEnd();
    }
    else
    {
      System.out.println("You escape barely alive!");
      ourHero.setHealth(ourHero.getHealth() - 30);
      gameEnd();
    }
  }

  private void gameEnd()
  {
    console.setImage("Dead.jpg");

    if (ourHero.getGold() >= 10 && ourHero.getMonstersDefeated() > 0)
    {
      System.out.println("You survived your journey with treasure and honor! You win!");
    }
    else if (ourHero.getGold() > 0 || ourHero.getHealth() > 0)
    {
      System.out.println("You live to fight another day, but adventure still awaits.");
    }
    else
    {
      System.out.println("You have fallen. Game over.");
    }

    inScanner.close();
  }
}
