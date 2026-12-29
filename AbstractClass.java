// Abstract class.
abstract class Players {
    protected String playerName;
    protected int jerseyno;

    Players(String playerName, int jerseyNo) {
        this.playerName = playerName;
        this.jerseyno = jerseyNo;
    }

    // Concreate method.
    public void greet() {
        System.out.println("Congratulation's for selecting 15 member's ODI squad");
    }

    // Abstract method's with no body implementation.
    abstract void batsmenStats(int totalMatches, double totalRuns, double highestScore, double strikeRate);

    abstract void bowlerStats(int totalMatches, int totalwiks, int highestwiks, double avg);
}

// Concreate classes.
class Batsmen extends Players {
    Batsmen(String playerName, int jerseyNo) {
        super(playerName, jerseyNo);
        // System.out.println("Rohit Sharma");
    }

    @Override
    void batsmenStats(int totalMatches, double totalRuns, double highestScore, double strikeRate) {
        // TODO Auto-generated method stub
        System.out.println("Total matches: " + totalMatches + " total runs: " + totalRuns + " highestScore is: "
                + highestScore + " strikeRate is: " + strikeRate);
    }

    @Override
    void bowlerStats(int totalMatches, int totalwiks, int highestwiks, double avg) {
        System.out.println("Total matches: " + totalMatches + " totalwiks: " + totalwiks + " Highestwiks are: "
                + highestwiks + " average is: " + avg);
    }
}

class Bowler extends Players {
    Bowler(String playerName, int jerseyNo) {
        super(playerName, jerseyNo);
        // System.out.println("Rohit Sharma");
    }

    @Override
    void batsmenStats(int totalMatches, double totalRuns, double highestScore, double strikeRate) {
        System.out.println("Total matches: " + totalMatches + " total runs: " + totalRuns + " highestScore is: "
                + highestScore + " strikeRate is: " + strikeRate);
    }

    @Override
    void bowlerStats(int totalMatches, int totalwiks, int highestwiks, double avg) {
        System.out.println("Total matches: " + totalMatches + " totalwiks: " + totalwiks + " Highestwiks are: "
                + highestwiks + " average is: " + avg);
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        // Task - 1: Implement the squad selection system which allows to select only 15
        // member's using abstract class.
        Batsmen rohit = new Batsmen("Rohit Sharma", 45);
        rohit.greet();
        rohit.batsmenStats(503, 12000.00, 264.0, 200.0);
        rohit.bowlerStats(503, 12, 3, 12.4);

        Bowler bumrah = new Bowler("Bumrah", 93);
        bumrah.greet();
        bumrah.batsmenStats(302, 90, 30, 80.8);
        bumrah.bowlerStats(302, 200, 5, 90.1);
    }
}