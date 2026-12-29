// Question - 1
abstract class Pen {
    abstract void write();
    
    abstract void refill();
}


// Question - 2
// Concreate class
class FountainPen extends Pen {
    @Override
    void write() {
        System.out.println("Writing with fountain pen.....");
    }

    @Override
    void refill() {
        System.out.println("refilled ink into the pen");
    }

    void changeNib() {
        System.out.println("Pen nib has been replaced");
    }
}

// Question - 3
interface BasicAnimal {
    void eat();

    void sleep();
}

class Monkey {
    void jump() {
        System.out.println("Monkey is jumping.....");
    }

    void bite() {
        System.out.println("Monkey has bite");
    }
}

class Human extends Monkey implements BasicAnimal {
    @Override
    public void eat() {
        System.out.println("Human is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping");
    }
}

// Question - 6
interface SmartTvRemote {
    void voiceSpeechOpeartor();
}

interface TvRemote extends SmartTvRemote {
    void switchOn();

    void switchOff();

    void increaseVolumn();

    void decreaseVolumn();
}

// Question - 7
// concreate class TV
class Tv implements TvRemote {
    @Override
    public void switchOn() {
        System.out.println("Tv is turning on....");
    }

    @Override
    public void switchOff() {
        System.out.println("Tv is turning off....");
    }

    @Override
    public void increaseVolumn() {
        System.out.println("Volumn is increasing........");
    }

    @Override
    public void decreaseVolumn() {
        System.out.println("Volumn is decreasing.........");
    }

    @Override
    public void voiceSpeechOpeartor() {
        System.out.println("Your voice has been recorded........");
    }
}

public class PracticeSet {
    public static void main(String[] args) {
        
    }
}