interface Animal {
    // Every method is defined with public implicitly.
    void eat();
}

interface Dog extends Animal {
    // Already method eat() has been inherited inside the Dog
    void dogName();
}

interface puppy extends Dog {
    void puppyName();
}

class Myclass implements puppy {
    // // Instance variables
    // int a;
    // String b;

    @Override
    public void dogName() {
        System.out.println("Tieson");
    }
    
    // Below methods are dead codes
    @Override
    public void eat() {
        System.out.println("Eating......");
    }
    
    @Override
    public void puppyName() {
        System.out.println("Adithya is puppy");
    }
}


public class Demo {
    public static void main(String[] args) {
        Myclass obj1 = new Myclass();
        obj1.dogName();
    }
}