public class Gull implements BirdBehaviours {

    @Override
    public void fly() {
        System.out.println("The gull flies away...");
    }

    @Override
    public void sing() {
        System.out.println("Give me your chips!");
    }

    @Override
    public String eat(String food) {
        return "The seagull eats your " + food + ".";
    }

    public static void main(String[] args) {
        Gull gull = new Gull();
        gull.fly();
        gull.sing();
        System.out.println(gull.eat("chips"));
    }
}