public class Penguin implements BirdBehaviours {

    @Override
    public void fly() {
        System.out.println("I can't fly...");
    }

    @Override
    public void sing() {
        System.out.println("Penguin noises!");
    }

    @Override
    public String eat(String food) {
        return "The penguin is eating " + food + " :)";
    }

    public static void main(String[] args) {
        Penguin penguin = new Penguin();
        penguin.fly();
        penguin.sing();
        System.out.println(penguin.eat("fish"));
    }
}