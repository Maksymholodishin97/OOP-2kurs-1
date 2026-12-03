package SOLID;

class Bird {
    String name;

    public Bird(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " їсть.");
    }

    public void walk() {
        System.out.println(name + " ходить.");
    }
}

interface Flyable {
    void fly();
}

class Eagle extends Bird implements Flyable {
    public Eagle(String name) {
        super(name);
    }

    @Override
    public void fly() {
        System.out.println(name + " високо літає.");
    }
}

class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }
}

public class Task3_LSP {
    public static void main(String[] args) {
        Bird[] birds = {
                new Eagle("Орел"),
                new Penguin("Пінгвін")
        };

        for (Bird bird : birds) {
            bird.eat();
            bird.walk();
        }

        Flyable flyingBird = new Eagle("Беркут");
        flyingBird.fly();
    }
}