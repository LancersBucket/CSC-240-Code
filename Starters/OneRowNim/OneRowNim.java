package Starters.OneRowNim;
public class OneRowNim
{   private int nSticks = 7;
    private int player = 1;
    public OneRowNim()
    {
    } // OneRowNim() constructor
    public OneRowNim(int sticks)
    {   nSticks = sticks;
    }  // OneRowNim() constructor2
    public OneRowNim(int sticks, int starter)
    {   nSticks = sticks;
        player = starter;
    }  // OneRowNim() constructor3
    
    /** New version of takeSticks */
    public boolean takeSticks(int num)
    {   if (num < 1) 
            return false;       // Error
        else if ( num > 3) 
              return false; // Error
        else              // this is a valid move
        {   
            nSticks = nSticks - num;
            player = 3 - player;
            return true;
        } // else
    } // takeSticks()

    public int getSticks()
    {   return nSticks;
    } // getSticks()
    public int getPlayer()
    {   return player;
    } // getPlayer()
    public boolean gameOver()
    {   return (nSticks <= 0);
    } // gameOver()
    public int getWinner()
    {   if (nSticks < 1) return getPlayer();
        else return 0;  //game is not over
    } // getWinner()
    public void report()
    {   System.out.println("Number of sticks left: " +
                                             getSticks());
        System.out.println("Next turn by player " +
                                             getPlayer());
    }   // report()

    public static void main(String[] args) 
    {   
        OneRowNim game = new OneRowNim();
        game.report();
        // Try error conditions
        System.out.println("Can I take 0 sticks? " + game.takeSticks(0));
        System.out.println("Can I take 4 sticks? " + game.takeSticks(4));
        game.report();
        // Try taking 3 sticks
        System.out.println("Can I take 3 sticks? " + game.takeSticks(-2));
        game.report();
    } // main()
  } // OneRowNim class
