public class Crow implements BirdBehaviours {

    @Override
    public void fly() {
        System.out.println("The crow flies away...");
    }

    @Override
    public void sing() {
        System.out.println("CAW CAW");
    }

    @Override
    public String eat(String food) {
        return "The crow is eating " + food + ".";
    }

    public static void main(String[] args) {
        Crow crow = new Crow();
        crow.fly();
        crow.sing();
        System.out.println(crow.eat("souls"));
    }
}